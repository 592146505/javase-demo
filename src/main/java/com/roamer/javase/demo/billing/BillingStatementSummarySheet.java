package com.roamer.javase.demo.billing;

import cn.hutool.core.date.DateUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.Head;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.util.MapUtils;
import com.alibaba.excel.write.handler.CellWriteHandler;
import com.alibaba.excel.write.handler.RowWriteHandler;
import com.alibaba.excel.write.handler.context.CellWriteHandlerContext;
import com.alibaba.excel.write.handler.context.RowWriteHandlerContext;
import com.alibaba.excel.write.metadata.WriteTable;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.HorizontalCellStyleStrategy;
import com.alibaba.excel.write.style.column.AbstractColumnWidthStyleStrategy;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * BillingStatementSummarySheet
 *
 * @author roamer
 * @date 2024-11-03
 */
public class BillingStatementSummarySheet extends BillingStatementSheet {

    private final List<List<String>> dataList;
    private final Map<Integer, Set<Integer>> rowDiffColumns;

    public BillingStatementSummarySheet(String sheetName, BillingStatementSummaryExportModel summaryData) {
        super(sheetName);
        this.dataList = buildWriterDataList(summaryData);
        this.rowDiffColumns = getRowDiffColumns(summaryData);
    }


    @Override
    protected List<WriteTable> buildTables() {
        // 基础样式，头部和内容共用一个样式
        HorizontalCellStyleStrategy horizontalCellStyleStrategy = getBaseCellStyle();
        WriteTable writeTable = EasyExcel.writerTable(0)
                // 不要把第一行当表头
                .needHead(false)
                .registerWriteHandler(horizontalCellStyleStrategy)
                // 列宽 参考LongestMatchColumnWidthStyleStrategy
                .registerWriteHandler(new AbstractColumnWidthStyleStrategy() {
                    private static final int MAX_COLUMN_WIDTH = 255;
                    private static final int MIN_COLUMN_WIDTH = 20;

                    private final Map<Integer, Map<Integer, Integer>> cache = MapUtils.newHashMapWithExpectedSize(8);

                    @Override
                    protected void setColumnWidth(WriteSheetHolder writeSheetHolder, List<WriteCellData<?>> cellDataList, Cell cell,
                                                  Head head, Integer relativeRowIndex, Boolean isHead) {
                        boolean needSetWidth = isHead || !CollectionUtils.isEmpty(cellDataList);
                        if (!needSetWidth) {
                            return;
                        }
                        Map<Integer, Integer> maxColumnWidthMap = cache.computeIfAbsent(writeSheetHolder.getSheetNo(), key -> new HashMap<>(16));
                        // 获取自适应宽度
                        Integer columnWidth = dataLength(cellDataList, cell, isHead);
                        if (columnWidth < 0) {
                            return;
                        }
                        // 比最大宽度大
                        if (columnWidth > MAX_COLUMN_WIDTH) {
                            columnWidth = MAX_COLUMN_WIDTH;
                        }
                        // 比最小宽度小
                        if (columnWidth < MIN_COLUMN_WIDTH) {
                            columnWidth = MIN_COLUMN_WIDTH;
                        }
                        Integer maxColumnWidth = maxColumnWidthMap.get(cell.getColumnIndex());
                        if (maxColumnWidth == null || columnWidth > maxColumnWidth) {
                            maxColumnWidthMap.put(cell.getColumnIndex(), columnWidth);
                            writeSheetHolder.getSheet().setColumnWidth(cell.getColumnIndex(), columnWidth * 256);
                        }
                    }

                    private Integer dataLength(List<WriteCellData<?>> cellDataList, Cell cell, Boolean isHead) {
                        if (isHead) {
                            return cell.getStringCellValue().getBytes().length;
                        }
                        WriteCellData<?> cellData = cellDataList.get(0);
                        CellDataTypeEnum type = cellData.getType();
                        if (type == null) {
                            return -1;
                        }
                        switch (type) {
                            case STRING:
                                return cellData.getStringValue().getBytes().length;
                            case BOOLEAN:
                                return cellData.getBooleanValue().toString().getBytes().length;
                            case NUMBER:
                                return cellData.getNumberValue().toString().getBytes().length;
                            default:
                                return -1;
                        }
                    }
                })
                // 处理单元格背景色
                .registerWriteHandler(new CellWriteHandler() {
                    @Override
                    public void afterCellDispose(CellWriteHandlerContext context) {
                        // 1、2行GREY_25_PERCENT
                        if (context.getRelativeRowIndex() < 2) {
                            // 第一个单元格
                            WriteCellData<?> cellData = context.getFirstCellData();
                            // 这里需要去cellData 获取样式
                            WriteCellStyle writeCellStyle = cellData.getOrCreateStyle();
                            writeCellStyle.setFillForegroundColor((short) 67);
                            // 这里需要指定 FillPatternType 为FillPatternType.SOLID_FOREGROUND
                            writeCellStyle.setFillPatternType(FillPatternType.SOLID_FOREGROUND);
                        }
                        // 3行灰色
                        if (context.getRelativeRowIndex() == 2) {
                            // 第一个单元格
                            WriteCellData<?> cellData = context.getFirstCellData();
                            // 这里需要去cellData 获取样式
                            WriteCellStyle writeCellStyle = cellData.getOrCreateStyle();
                            writeCellStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
                            // 这里需要指定 FillPatternType 为FillPatternType.SOLID_FOREGROUND
                            writeCellStyle.setFillPatternType(FillPatternType.SOLID_FOREGROUND);
                        }
                    }
                })
                // 处理字体
                .registerWriteHandler(new CellWriteHandler() {
                    @Override
                    public void afterCellDispose(CellWriteHandlerContext context) {
                        Set<Integer> diffColumns = rowDiffColumns.get(context.getRelativeRowIndex());
                        // 红色标记的第D列
                        if (CollectionUtils.isNotEmpty(diffColumns) && diffColumns.contains(context.getColumnIndex())) {
                            WriteCellData<?> cellData = context.getFirstCellData();
                            WriteCellStyle writeCellStyle = cellData.getOrCreateStyle();
                            WriteFont font = new WriteFont();
                            WriteFont.merge(writeCellStyle.getWriteFont(), font);
                            font.setColor(IndexedColors.RED.getIndex());
                            writeCellStyle.setWriteFont(font);
                        }
                    }
                })
                // 处理居中
                .registerWriteHandler(new CellWriteHandler() {
                    @Override
                    public void afterCellDispose(CellWriteHandlerContext context) {
                        // 1、2行不居中
                        if (context.getRelativeRowIndex() < 2) {
                            WriteCellData<?> cellData = context.getFirstCellData();
                            WriteCellStyle writeCellStyle = cellData.getOrCreateStyle();
                            writeCellStyle.setHorizontalAlignment(HorizontalAlignment.LEFT);
                        }
                    }
                })
                // 处理合并
                .registerWriteHandler(new RowWriteHandler() {
                    @Override
                    public void afterRowDispose(RowWriteHandlerContext context) {
                        // 1、2行分别执行合并A-D列
                        if (context.getRelativeRowIndex() < 2) {
                            CellRangeAddress cellRangeAddress = new CellRangeAddress(
                                    context.getRowIndex(),
                                    context.getRowIndex(),
                                    0,
                                    3);
                            context.getWriteSheetHolder().getSheet().addMergedRegionUnsafe(cellRangeAddress);
                        }
                        // 最后两行分别执行合并B-D列
                        if (context.getRelativeRowIndex() >= dataList.size() - 2) {
                            CellRangeAddress cellRangeAddress = new CellRangeAddress(
                                    context.getRowIndex(),
                                    context.getRowIndex(),
                                    1,
                                    3);
                            context.getWriteSheetHolder().getSheet().addMergedRegionUnsafe(cellRangeAddress);
                        }
                    }
                })
                .build();
        return Collections.singletonList(writeTable);
    }

    private static HorizontalCellStyleStrategy getBaseCellStyle() {
        WriteCellStyle contentCellStyle = new WriteCellStyle();
        // 字体
        WriteFont contentFont = new WriteFont();
        contentCellStyle.setWriteFont(contentFont);
        // 居中
        contentCellStyle.setHorizontalAlignment(HorizontalAlignment.CENTER);
        contentCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        // 边框
        contentCellStyle.setBorderTop(BorderStyle.THIN);
        contentCellStyle.setBorderBottom(BorderStyle.THIN);
        contentCellStyle.setBorderLeft(BorderStyle.THIN);
        contentCellStyle.setBorderRight(BorderStyle.THIN);
        return new HorizontalCellStyleStrategy(contentCellStyle, contentCellStyle);
    }

    @Override
    protected List<List<?>> getWriterDataList() {
        return Collections.singletonList(dataList);
    }

    private static Map<Integer, Set<Integer>> getRowDiffColumns(BillingStatementSummaryExportModel summaryExportModel) {
        Map<Integer, Set<Integer>> rowDiffColumns = new HashMap<>();
        for (int i = 0; i < summaryExportModel.getItemList().size(); i++) {
            BillingStatementSummaryExportModel.DataItem item = summaryExportModel.getItemList().get(i);
            // 标记差异
            Set<Integer> diffColumns = item.getDiffColumns();
            if (CollectionUtils.isNotEmpty(diffColumns)) {
                // 前面有3行，所以+3
                rowDiffColumns.put(3 + i, diffColumns);
            }
        }
        return rowDiffColumns;
    }

    private static List<List<String>> buildWriterDataList(BillingStatementSummaryExportModel summaryExportModel) {
        List<List<String>> dataList = new ArrayList<>();

        // 添加头部信息
        dataList.add(Collections.singletonList("对账月份：" + DateUtil.format(summaryExportModel.getMonth(), "yyyy年MM月")));
        dataList.add(Collections.singletonList("快递方：" + summaryExportModel.getDeliveryCompanyName()));
        // 数据表头
        dataList.add(Arrays.asList("", "系统数据", "三方数据", "差额"));
        // 数据
        for (BillingStatementSummaryExportModel.DataItem item : summaryExportModel.getItemList()) {
            dataList.add(Arrays.asList(
                    item.getName(),
                    toStrValue(item.getSystem(), item.isAmountType(), false),
                    toStrValue(item.getThird(), item.isAmountType(), false),
                    toStrValue(item.getSystem().subtract(item.getThird()), item.isAmountType(), item.isAmountType())
            ));
        }
        // 对账一致快递单数量
        dataList.add(Arrays.asList("对账一致快递单数量", toStrValue(summaryExportModel.getConsistentQuantity())));
        // 对账不一致快递单数量
        dataList.add(Arrays.asList("对账不一致快递单数量", toStrValue(summaryExportModel.getInconsistentQuantity())));
        // 填充空白用于对齐列
        return alignmentCol(dataList);
    }

    private static List<List<String>> alignmentCol(List<List<String>> dataList) {
        List<List<String>> result = new ArrayList<>();
        int maxCol = dataList.stream().map(List::size).max(Integer::compareTo).orElse(0);
        for (List<String> row : dataList) {
            if (row.size() < maxCol) {
                row = new ArrayList<>(row);
                while (row.size() < maxCol) {
                    row.add("");
                }
            }
            result.add(row);
        }
        return result;
    }

    private static String toStrValue(Object o) {
        return Optional.ofNullable(o).orElse("0").toString();
    }


    private static String toStrValue(BigDecimal o, boolean isAmount, boolean bracketFlag) {
        return (bracketFlag ? "(" : "") + (isAmount ? "¥" : "") + Optional.ofNullable(o).orElse(BigDecimal.ZERO) + (bracketFlag ? ")" : "");
    }
}
