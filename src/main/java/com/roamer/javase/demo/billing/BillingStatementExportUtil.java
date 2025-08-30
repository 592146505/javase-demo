package com.roamer.javase.demo.billing;

import cn.hutool.core.bean.BeanUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.util.StringUtils;
import org.apache.commons.collections4.CollectionUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * BillingStatementExportUtil
 *
 * @author roamer
 * @date 2024-11-03
 */
public class BillingStatementExportUtil {

    public static void export(String pathName, Date month, String deliveryCompanyName, List<BillingStatementDetailInfo> detailInfos) {
        // 累加器
        BillingStatementSummaryExportModel.Accumulator accumulator = new BillingStatementSummaryExportModel.Accumulator();
        // 导出明细数据
        List<BillingStatementDetailExportModel> detailExportDataList = new ArrayList<>(detailInfos.size());
        for (BillingStatementDetailInfo detailInfo : detailInfos) {
            // 转导出模型
            BillingStatementDetailExportModel detailExportModel = convertToDetailExportModel(detailInfo);

            detailExportDataList.add(detailExportModel);

            // 汇总
            summary(detailInfo, detailExportModel, accumulator);
        }

        // 导出汇总数据
        BillingStatementSummaryExportModel convertToSummaryExportModel = convertToSummaryExportModel(month, deliveryCompanyName, accumulator);

        try (ExcelWriter excelWriter = EasyExcel.write(pathName).build()) {
            new BillingStatementSummarySheet("对账统计", convertToSummaryExportModel).exportSheet(excelWriter);
            new BillingStatementDetailSheet("对账明细", detailExportDataList).exportSheet(excelWriter);
        }
    }

    private static BillingStatementDetailExportModel convertToDetailExportModel(BillingStatementDetailInfo detailInfo) {
        BillingStatementDetailExportModel exportModel = BeanUtil.toBean(detailInfo, BillingStatementDetailExportModel.class);
        BigDecimal sysExpressDueAmount = Stream.of(detailInfo.getSysPayableFee(),
                detailInfo.getSysSendonRebackFee(),
                detailInfo.getSysPackageFee(),
                detailInfo.getSysFreshFee(),
                detailInfo.getSysOthersFee()
        ).filter(Objects::nonNull).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
        BigDecimal importExpressDueAmount = Stream.of(detailInfo.getSysPayableFee(),
                detailInfo.getImportSendonRebackFee(),
                detailInfo.getImportPackageFee(),
                detailInfo.getImportFreshFee(),
                detailInfo.getImportOthersFee()
        ).filter(Objects::nonNull).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
        exportModel.setSysExpressDueAmount(sysExpressDueAmount);
        exportModel.setImportExpressDueAmount(importExpressDueAmount);
        // 执行diff
        exportModel.diff();
        return exportModel;
    }

    private static BillingStatementSummaryExportModel convertToSummaryExportModel(Date month, String deliveryCompanyName, BillingStatementSummaryExportModel.Accumulator accumulator) {
        BillingStatementSummaryExportModel summaryExportModel = new BillingStatementSummaryExportModel();
        summaryExportModel.setMonth(month);
        summaryExportModel.setDeliveryCompanyName(deliveryCompanyName);
        summaryExportModel.setItemList(Arrays.asList(
                new BillingStatementSummaryExportModel.DataItem().setName("快递单总量")
                        .setSystem(BigDecimal.valueOf(accumulator.getSysQuantity()))
                        .setThird(BigDecimal.valueOf(accumulator.getImportQuantity()))
                        .setDiffNumber(accumulator.getImportPayableFee()),
                new BillingStatementSummaryExportModel.DataItem().setName("应付运费合计")
                        .setSystem(accumulator.getSysPayableFee())
                        .setThird(accumulator.getImportPayableFee())
                        .setDiffNumber(accumulator.getImportPayableFee())
                        .setAmountType(true),
                new BillingStatementSummaryExportModel.DataItem().setName("其他增值费用合计")
                        .setSystem(accumulator.getSysAllOtherCost())
                        .setThird(accumulator.getImportAllOtherCost())
                        .setDiffNumber(accumulator.getSysAllOtherCost().subtract(accumulator.getImportAllOtherCost()))
                        .setAmountType(true),
                new BillingStatementSummaryExportModel.DataItem().setName("应付金额合计")
                        .setSystem(accumulator.getSysExpressDueAmount())
                        .setThird(accumulator.getImportExpressDueAmount())
                        .setDiffNumber(accumulator.getSysExpressDueAmount().subtract(accumulator.getImportExpressDueAmount()))
                        .setAmountType(true)
        ));
        for (BillingStatementSummaryExportModel.DataItem item : summaryExportModel.getItemList()) {
            item.diff();
        }
        summaryExportModel.setConsistentQuantity(accumulator.getConsistentQuantity());
        summaryExportModel.setInconsistentQuantity(accumulator.getInconsistentQuantity());
        return summaryExportModel;
    }


    private static void summary(BillingStatementDetailInfo detailInfo, BillingStatementDetailExportModel detailExportModel, BillingStatementSummaryExportModel.Accumulator accumulator) {
        // 快递单总量
        if (StringUtils.isNotBlank(detailExportModel.getSysWaybillNo())) {
            accumulator.addSysQuantity();
        }
        if (StringUtils.isNotBlank(detailExportModel.getImportWaybillNo())) {
            accumulator.addImportQuantity();
        }
        // 应付运费合计
        accumulator.addSysPayableFee(detailInfo.getSysPayableFee());
        accumulator.addImportPayableFee(detailInfo.getImportPayableFee());
        // 其他增值费用合计
        accumulator.addSysAllOtherCost(detailInfo.getSysSendonRebackFee());
        accumulator.addSysAllOtherCost(detailInfo.getSysPackageFee());
        accumulator.addSysAllOtherCost(detailInfo.getSysFreshFee());
        accumulator.addSysAllOtherCost(detailInfo.getSysOthersFee());
        accumulator.addImportAllOtherCost(detailInfo.getImportSendonRebackFee());
        accumulator.addImportAllOtherCost(detailInfo.getImportPackageFee());
        accumulator.addImportAllOtherCost(detailInfo.getImportFreshFee());
        accumulator.addImportAllOtherCost(detailInfo.getImportOthersFee());
        // 差异
        if (CollectionUtils.isEmpty(detailExportModel.getDiffColumns())) {
            accumulator.addConsistentQuantity();
        } else {
            accumulator.addInconsistentQuantity();
        }
    }
}
