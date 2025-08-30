package com.roamer.javase.demo.billing;

import lombok.Data;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;

/**
 * BillingStatementDetailInfo
 *
 * @author roamer
 * @date 2024-11-03
 */
@Accessors(chain = true)
@Data
public class BillingStatementDetailInfo {

    /**
     * 系统数据-下单时间
     */
    private Date sysOrderTime;

    /**
     * 系统数据-快递单号
     */
    private String sysWaybillNo;

    /**
     * 系统数据-商户名称
     */
    private String sysTraderName;

    /**
     * 系统数据-收件人
     */
    private String sysReceiverName;

    /**
     * 系统数据-收件人手机
     */
    private String sysReceiverPhoneNumber;

    /**
     * 系统数据-目的地省
     */
    private String sysRProv;

    /**
     * 系统数据-收件人地址
     */
    private String sysReceiveAddress;

    /**
     * 系统数据-快递渠道
     */
    private String sysChannelName;

    /**
     * 系统数据-快递产品
     */
    private String sysExpProdName;

    /**
     * 系统数据-来源
     */
    private String sourceTypeName;

    /**
     * 系统数据-运单状态
     */
    private String waybillStatus;

    /**
     * 系统数据-实际重量
     */
    private BigDecimal sysGoodsWeight;

    /**
     * 系统数据-应付运费
     */
    private BigDecimal sysPayableFee;

    /**
     * 系统数据-增值服务费-转寄/退回费用
     */
    private BigDecimal sysSendonRebackFee;

    /**
     * 系统数据-增值服务费-包装费用
     */
    private BigDecimal sysPackageFee;

    /**
     * 系统数据-增值服务费-保鲜费用
     */
    private BigDecimal sysFreshFee;

    /**
     * 系统数据-增值服务费-其他费用
     */
    private BigDecimal sysOthersFee;

    /**
     * 快递月账单数据-日期
     */
    private Date importOriginTime;

    /**
     * 快递月账单数据-目的地省
     */
    private String importWaybillNo;

    /**
     * 快递月账单数据-目的地省
     */
    private String importRProv;

    /**
     * 快递月账单数据-快递产品
     */
    private String importExpProdName;

    /**
     * 快递月账单数据-计费重量
     */
    private BigDecimal importGoodsWeight;

    /**
     * 快递月账单数据-应付运费
     */
    private BigDecimal importPayableFee;

    /**
     * 快递月账单数据-增值服务费-转寄/退回费
     */
    private BigDecimal importSendonRebackFee;


    /**
     * 快递月账单数据-增值服务费-包装费用
     */
    private BigDecimal importPackageFee;

    /**
     * 快递月账单数据-增值服务费-保鲜费用
     */
    private BigDecimal importFreshFee;

    /**
     * 快递月账单数据-增值服务费-其他费用
     */
    private BigDecimal importOthersFee;

}
