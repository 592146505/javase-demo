package com.roamer.javase.demo.billing;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.write.handler.CellWriteHandler;
import com.alibaba.excel.write.handler.RowWriteHandler;
import com.alibaba.excel.write.handler.context.CellWriteHandlerContext;
import com.alibaba.excel.write.handler.context.RowWriteHandlerContext;
import com.alibaba.excel.write.metadata.WriteTable;
import com.alibaba.excel.write.metadata.style.WriteCellStyle;
import com.alibaba.excel.write.metadata.style.WriteFont;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * BillingStatementDetailSheet
 *
 * @author roamer
 * @date 2024-11-03
 */
public class BillingStatementDetailSheet extends BillingStatementSheet {

    private final List<BillingStatementDetailExportModel> detailTableDataList;
    private final Map<Integer, Set<Integer>> rowDiffColumns;

    private final List<BillingStatementDetailSumExportModel> sumTableDataList;

    public BillingStatementDetailSheet(String sheetName, List<BillingStatementDetailExportModel> dataList) {
        super(sheetName);
        this.detailTableDataList = dataList;
        this.rowDiffColumns = getRowDiffColumns(dataList);
        this.sumTableDataList = getSumTableDataList(dataList);
    }

    @Override
    protected List<WriteTable> buildTables() {
        // 明细table
        WriteTable detailTable = EasyExcel.writerTable(0)
                .needHead(true)
                .head(BillingStatementDetailExportModel.class)
                // 自适应宽度
                .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy())
                // 处理字体
                .registerWriteHandler(new CellWriteHandler() {
                    @Override
                    public void afterCellDispose(CellWriteHandlerContext context) {
                        // 红色标记
                        if (Objects.equals(context.getHead(), true)){
                            return;
                        }
                        Set<Integer> diffColumns = rowDiffColumns.get(context.getRelativeRowIndex());
                        if (CollectionUtils.isNotEmpty(diffColumns) && diffColumns.contains(context.getColumnIndex())) {
                            WriteCellData<?> cellData = context.getFirstCellData();
                            WriteCellStyle writeCellStyle = cellData.getOrCreateStyle();
                            WriteFont font = new WriteFont();
                            WriteFont.merge(writeCellStyle.getWriteFont(), font);
                            font.setColor(IndexedColors.RED.getIndex());
                            writeCellStyle.setWriteFont(font);
                        }
                    }
                }).build();

        // 合计table
        WriteTable sumTable = EasyExcel.writerTable(1)
                .needHead(false)
                .head(BillingStatementDetailSumExportModel.class)// 处理合并
                .registerWriteHandler(new RowWriteHandler() {
                    @Override
                    public void afterRowDispose(RowWriteHandlerContext context) {
                        // 执行合并A-L列
                        CellRangeAddress cellRangeAddress = new CellRangeAddress(
                                context.getRowIndex(),
                                context.getRowIndex(),
                                0,
                                11);

                        // 执行合并S-W列
                        CellRangeAddress cellRangeAddress2 = new CellRangeAddress(
                                context.getRowIndex(),
                                context.getRowIndex(),
                                18,
                                22);
                        context.getWriteSheetHolder().getSheet().addMergedRegionUnsafe(cellRangeAddress);
                        context.getWriteSheetHolder().getSheet().addMergedRegionUnsafe(cellRangeAddress2);
                    }
                })
                .build();
        return Arrays.asList(detailTable, sumTable);
    }

    @Override
    protected List<List<?>> getWriterDataList() {
        return Arrays.asList(detailTableDataList, sumTableDataList);
    }

    private Map<Integer, Set<Integer>> getRowDiffColumns(List<BillingStatementDetailExportModel> list) {
        Map<Integer, Set<Integer>> rowDiffColumns = new HashMap<>();
        for (int i = 0; i < list.size(); i++) {
            BillingStatementDetailExportModel item = list.get(i);
            // 标记差异
            Set<Integer> diffColumns = item.getDiffColumns();
            if (CollectionUtils.isNotEmpty(diffColumns)) {
                rowDiffColumns.put(i, diffColumns);
            }
        }
        return rowDiffColumns;
    }

    private List<BillingStatementDetailSumExportModel> getSumTableDataList(List<BillingStatementDetailExportModel> dataList) {
        BillingStatementDetailSumExportModel sumTableData = new BillingStatementDetailSumExportModel();
        sumTableData.setSysName("合计");
        sumTableData.setImportName("合计");
        BigDecimal sysPayableFee = BigDecimal.ZERO;
        BigDecimal sysSendonRebackFee = BigDecimal.ZERO;
        BigDecimal sysPackageFee = BigDecimal.ZERO;
        BigDecimal sysFreshFee = BigDecimal.ZERO;
        BigDecimal sysOthersFee = BigDecimal.ZERO;
        BigDecimal importPayableFee = BigDecimal.ZERO;
        BigDecimal importSendonRebackFee = BigDecimal.ZERO;
        BigDecimal importPackageFee = BigDecimal.ZERO;
        BigDecimal importFreshFee = BigDecimal.ZERO;
        BigDecimal importOthersFee = BigDecimal.ZERO;

        for (BillingStatementDetailExportModel data : dataList) {
            sysPayableFee = sysPayableFee.add(Optional.ofNullable(data.getSysPayableFee()).orElse(BigDecimal.ZERO));
            sysSendonRebackFee = sysSendonRebackFee.add(Optional.ofNullable(data.getSysSendonRebackFee()).orElse(BigDecimal.ZERO));
            sysPackageFee = sysPackageFee.add(Optional.ofNullable(data.getSysPackageFee()).orElse(BigDecimal.ZERO));
            sysFreshFee = sysFreshFee.add(Optional.ofNullable(data.getSysFreshFee()).orElse(BigDecimal.ZERO));
            sysOthersFee = sysOthersFee.add(Optional.ofNullable(data.getSysOthersFee()).orElse(BigDecimal.ZERO));
            importPayableFee = importPayableFee.add(Optional.ofNullable(data.getImportPayableFee()).orElse(BigDecimal.ZERO));
            importSendonRebackFee = importSendonRebackFee.add(Optional.ofNullable(data.getImportSendonRebackFee()).orElse(BigDecimal.ZERO));
            importPackageFee = importPackageFee.add(Optional.ofNullable(data.getImportPackageFee()).orElse(BigDecimal.ZERO));
            importFreshFee = importFreshFee.add(Optional.ofNullable(data.getImportFreshFee()).orElse(BigDecimal.ZERO));
            importOthersFee = importOthersFee.add(Optional.ofNullable(data.getImportOthersFee()).orElse(BigDecimal.ZERO));
        }
        sumTableData.setSysPayableFee(sysPayableFee);
        sumTableData.setSysSendonRebackFee(sysSendonRebackFee);
        sumTableData.setSysPackageFee(sysPackageFee);
        sumTableData.setSysFreshFee(sysFreshFee);
        sumTableData.setSysOthersFee(sysOthersFee);
        sumTableData.setSysExpressDueAmount(
                sysPayableFee
                        .add(sysSendonRebackFee)
                        .add(sysPackageFee)
                        .add(sysFreshFee)
                        .add(sysOthersFee)
        );
        sumTableData.setImportPayableFee(importPayableFee);
        sumTableData.setImportSendonRebackFee(importSendonRebackFee);
        sumTableData.setImportPackageFee(importPackageFee);
        sumTableData.setImportFreshFee(importFreshFee);
        sumTableData.setImportOthersFee(importOthersFee);
        sumTableData.setImportExpressDueAmount(
                importPayableFee
                        .add(importSendonRebackFee)
                        .add(importPackageFee)
                        .add(importFreshFee)
                        .add(importOthersFee)
        );
        return Collections.singletonList(sumTableData);
    }
}
