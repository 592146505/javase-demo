package com.roamer.javase.demo.billing;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.HorizontalAlignmentEnum;
import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

/**
 * BillingStatementDetailSumExportModel
 *
 * @author roamer
 * @date 2024-11-03
 */
@Accessors(chain = true)
@Data
public class BillingStatementDetailSumExportModel {

    /**
     * 系统数据-合计
     */
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
    @ExcelProperty(value = "合计", index = 0)
    private String sysName;

    /**
     * 系统数据-应付运费
     */
    @ExcelProperty(value = "应付运费", index = 12)
    private BigDecimal sysPayableFee;

    /**
     * 系统数据-增值服务费-转寄/退回费用
     */
    @ExcelProperty(value = "转寄/退回费用", index = 13)
    private BigDecimal sysSendonRebackFee;

    /**
     * 系统数据-增值服务费-包装费用
     */
    @ExcelProperty(value = "包装费用", index = 14)
    private BigDecimal sysPackageFee;

    /**
     * 系统数据-增值服务费-保鲜费用
     */
    @ExcelProperty(value = "保鲜费用", index = 15)
    private BigDecimal sysFreshFee;

    /**
     * 系统数据-增值服务费-其他费用
     */
    @ExcelProperty(value = "其他费用", index = 16)
    private BigDecimal sysOthersFee;

    /**
     * 系统数据-合计应付金额
     */
    @ExcelProperty(value = "合计应付金额", index = 17)
    private BigDecimal sysExpressDueAmount;

    /**
     * 快递月账单数据-合计
     */
    @ContentStyle(horizontalAlignment = HorizontalAlignmentEnum.CENTER)
    @ExcelProperty(value = "合计", index = 18)
    private String importName;

    /**
     * 系统数据-应付运费
     */
    @ExcelProperty(value = "应付运费", index = 23)
    private BigDecimal importPayableFee;

    /**
     * 系统数据-增值服务费-转寄/退回费用
     */
    @ExcelProperty(value = "转寄/退回费用", index = 24)
    private BigDecimal importSendonRebackFee;

    /**
     * 系统数据-增值服务费-包装费用
     */
    @ExcelProperty(value = "包装费用", index = 25)
    private BigDecimal importPackageFee;

    /**
     * 系统数据-增值服务费-保鲜费用
     */
    @ExcelProperty(value = "保鲜费用", index = 26)
    private BigDecimal importFreshFee;

    /**
     * 系统数据-增值服务费-其他费用
     */
    @ExcelProperty(value = "其他费用", index = 27)
    private BigDecimal importOthersFee;

    /**
     * 系统数据-合计应付金额
     */
    @ExcelProperty(value = "合计应付金额", index = 28)
    private BigDecimal importExpressDueAmount;

}
