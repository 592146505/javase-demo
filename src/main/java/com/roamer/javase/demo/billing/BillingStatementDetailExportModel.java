package com.roamer.javase.demo.billing;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.format.DateTimeFormat;
import com.alibaba.excel.annotation.write.style.HeadStyle;
import com.alibaba.excel.converters.date.DateStringConverter;
import com.alibaba.excel.enums.poi.FillPatternTypeEnum;
import com.alibaba.excel.util.StringUtils;
import lombok.Data;
import lombok.experimental.Accessors;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.poi.ss.usermodel.IndexedColors;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * BillingStatementDetailExportModel
 *
 * @author roamer
 * @date 2024-11-03
 */
@Accessors(chain = true)
@Data
public class BillingStatementDetailExportModel {
    /**
     * @see IndexedColors#LIGHT_GREEN
     */
    private static final int COLOR_LIGHT_GREEN = 42;
    /**
     * @see IndexedColors#TAN
     */
    private static final int COLOR_TAN = 47;
    /**
     * @see IndexedColors#LEMON_CHIFFON
     */
    private static final int COLOR_LEMON_CHIFFON = 26;

    /**
     * 系统数据-下单时间
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @DateTimeFormat("yyyy-MM-dd HH:mm:ss")
    @ExcelProperty(value = {"系统数据", "下单时间"}, index = 0, converter = DateStringConverter.class)
    private Date sysOrderTime;

    /**
     * 系统数据-快递单号
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "快递单号"}, index = 1)
    private String sysWaybillNo;

    /**
     * 系统数据-商户名称
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "商户名称"}, index = 2)
    private String sysTraderName;

    /**
     * 系统数据-收件人
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "收件人"}, index = 3)
    private String sysReceiverName;

    /**
     * 系统数据-收件人手机
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "收件人手机"}, index = 4)
    private String sysReceiverPhoneNumber;

    /**
     * 系统数据-目的地省
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "目的地省"}, index = 5)
    private String sysRProv;

    /**
     * 系统数据-收件人地址
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "收件人地址"}, index = 6)
    private String sysReceiveAddress;

    /**
     * 系统数据-快递渠道
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "快递渠道"}, index = 7)
    private String sysChannelName;

    /**
     * 系统数据-快递产品
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "快递产品"}, index = 8)
    private String sysExpProdName;

    /**
     * 系统数据-来源
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "来源"}, index = 9)
    private String sourceTypeName;

    /**
     * 系统数据-运单状态
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "运单状态"}, index = 10)
    private String waybillStatus;

    /**
     * 系统数据-实际重量
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "实际重量"}, index = 11)
    private BigDecimal sysGoodsWeight;

    /**
     * 系统数据-应付运费
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "应付运费"}, index = 12)
    private BigDecimal sysPayableFee;

    /**
     * 系统数据-增值服务费-转寄/退回费用
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "增值服务费", "转寄/退回费用"}, index = 13)
    private BigDecimal sysSendonRebackFee;

    /**
     * 系统数据-增值服务费-包装费用
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "增值服务费", "包装费用"}, index = 14)
    private BigDecimal sysPackageFee;

    /**
     * 系统数据-增值服务费-保鲜费用
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "增值服务费", "保鲜费用"}, index = 15)
    private BigDecimal sysFreshFee;

    /**
     * 系统数据-增值服务费-其他费用
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "增值服务费", "其他费用"}, index = 16)
    private BigDecimal sysOthersFee;

    /**
     * 系统数据-合计应付金额
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LIGHT_GREEN)
    @ExcelProperty(value = {"系统数据", "合计应付金额"}, index = 17)
    private BigDecimal sysExpressDueAmount;

    /**
     * 快递月账单数据-日期
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @DateTimeFormat("MM-dd")
    @ExcelProperty(value = {"快递月账单数据", "日期"}, index = 18, converter = DateStringConverter.class)
    private Date importOriginTime;

    /**
     * 快递月账单数据-目的地省
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "快递单号"}, index = 19)
    private String importWaybillNo;

    /**
     * 快递月账单数据-目的地省
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "目的地省"}, index = 20)
    private String importRProv;

    /**
     * 快递月账单数据-快递产品
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "快递产品"}, index = 21)
    private String importExpProdName;

    /**
     * 快递月账单数据-计费重量
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "计费重量"}, index = 22)
    private BigDecimal importGoodsWeight;

    /**
     * 快递月账单数据-应付运费
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "应付运费"}, index = 23)
    private BigDecimal importPayableFee;

    /**
     * 快递月账单数据-增值服务费-转寄/退回费
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "增值服务费", "转寄/退回费"}, index = 24)
    private BigDecimal importSendonRebackFee;


    /**
     * 快递月账单数据-增值服务费-包装费用
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "增值服务费", "包装费用"}, index = 25)
    private BigDecimal importPackageFee;

    /**
     * 快递月账单数据-增值服务费-保鲜费用
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "增值服务费", "保鲜费用"}, index = 26)
    private BigDecimal importFreshFee;

    /**
     * 快递月账单数据-增值服务费-其他费用
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "增值服务费", "其他费用"}, index = 27)
    private BigDecimal importOthersFee;

    /**
     * 快递月账单数据-合计应付金额
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_TAN)
    @ExcelProperty(value = {"快递月账单数据", "合计应付金额"}, index = 28)
    private BigDecimal importExpressDueAmount;

    /**
     * 快递月账单数据-对账结果
     */
    @HeadStyle(fillPatternType = FillPatternTypeEnum.SOLID_FOREGROUND, fillForegroundColor = COLOR_LEMON_CHIFFON)
    @ExcelProperty(value = "对账结果", index = 29)
    private String compareResultStr;

    /**
     * 不一致的列
     */
    @ExcelIgnore
    private Set<Integer> diffColumns;

    public void diff() {
        Set<Integer> diffColumns = new HashSet<>();
        List<String> messages = new ArrayList<>();
        // 系统数据不存在
        if (StringUtils.isBlank(getSysWaybillNo()) && StringUtils.isNotBlank(getImportWaybillNo())) {
            // 清空系统数据
            cleanSystemData();
            messages.add("系统缺失本快递单");
            // 设置结果
            setCompareResultStr(String.join("、", messages));
            // 把所有快递月账单数据列加入差异列 18-28
            diffColumns.addAll(Arrays.asList(18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28));
            setDiffColumns(diffColumns);
            return;
        }
        // 快递月账单数据不存在
        if (StringUtils.isNotBlank(getSysWaybillNo()) && StringUtils.isBlank(getImportWaybillNo())) {
            // 清空快递月账单数据
            cleanImportData();
            messages.add("快递月账单缺失本快递单");
            // 设置结果
            setCompareResultStr(String.join("、", messages));
            // 把所有系统数据列加入差异列 0-17
            diffColumns.addAll(Arrays.asList(0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17));
            setDiffColumns(diffColumns);
            return;
        }
        // 对比
        // 目的地省
        if (!Objects.equals(getSysRProv(), getImportRProv())) {
            messages.add("目的地省");
            diffColumns.addAll(Arrays.asList(5, 20));
        }
        // 快递产品
        if (!Objects.equals(getSysExpProdName(), getImportExpProdName())) {
            messages.add("快递产品");
            diffColumns.addAll(Arrays.asList(8, 21));
        }
        // 实际重量
        if (!Objects.equals(getSysGoodsWeight(), getImportGoodsWeight())) {
            messages.add("实际重量");
            diffColumns.addAll(Arrays.asList(11, 22));
        }
        // 应付运费
        if (!Objects.equals(getSysPayableFee(), getImportPayableFee())) {
            messages.add("应付运费");
            diffColumns.addAll(Arrays.asList(12, 23));
        }
        // 转寄/退回费用
        if (!Objects.equals(getSysSendonRebackFee(), getImportSendonRebackFee())) {
            messages.add("转寄/退回费用");
            diffColumns.addAll(Arrays.asList(13, 24));
        }
        // 包装费用
        if (!Objects.equals(getSysPackageFee(), getImportPackageFee())) {
            messages.add("包装费用");
            diffColumns.addAll(Arrays.asList(14, 25));
        }
        // 保鲜费用
        if (!Objects.equals(getSysFreshFee(), getImportFreshFee())) {
            messages.add("保鲜费用");
            diffColumns.addAll(Arrays.asList(15, 26));
        }
        // 其他费用
        if (!Objects.equals(getSysOthersFee(), getImportOthersFee())) {
            messages.add("其他费用");
            diffColumns.addAll(Arrays.asList(16, 27));
        }
        // 合计应付
        if (!Objects.equals(getSysExpressDueAmount(), getImportExpressDueAmount())) {
            messages.add("合计应付");
            diffColumns.addAll(Arrays.asList(17, 28));
        }

        if (CollectionUtils.isEmpty(messages)) {
            messages.add("一致");
        } else {
            messages.add(messages.remove(messages.size() - 1) + "不一致");
        }
        // 设置结果
        setCompareResultStr(String.join("、", messages));
        setDiffColumns(diffColumns);
    }

    public void cleanSystemData() {
        this.setSysOrderTime(null);
        this.setSysWaybillNo(null);
        this.setSysTraderName(null);
        this.setSysReceiverName(null);
        this.setSysReceiverPhoneNumber(null);
        this.setSysRProv(null);
        this.setSysReceiveAddress(null);
        this.setSysChannelName(null);
        this.setSysExpProdName(null);
        this.setSourceTypeName(null);
        this.setWaybillStatus(null);
        this.setSysGoodsWeight(null);
        this.setSysPayableFee(null);
        this.setSysSendonRebackFee(null);
        this.setSysPackageFee(null);
        this.setSysFreshFee(null);
        this.setSysOthersFee(null);
        this.setSysExpressDueAmount(null);
    }

    public void cleanImportData() {
        this.setImportOriginTime(null);
        this.setImportWaybillNo(null);
        this.setImportRProv(null);
        this.setImportExpProdName(null);
        this.setImportGoodsWeight(null);
        this.setImportPayableFee(null);
        this.setImportSendonRebackFee(null);
        this.setImportPackageFee(null);
        this.setImportFreshFee(null);
        this.setImportOthersFee(null);
        this.setImportExpressDueAmount(null);
    }

}
