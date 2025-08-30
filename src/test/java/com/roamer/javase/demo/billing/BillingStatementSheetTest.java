package com.roamer.javase.demo.billing;

import cn.hutool.core.util.RandomUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class BillingStatementSheetTest {

    @Test
    public void exportSheet() {
        try (ExcelWriter excelWriter = EasyExcel.write("./test.xlsx").build()) {
            // 第1个sheet
            new BillingStatementSummarySheet("对账统计", getTestSummaryData()).exportSheet(excelWriter);
            // 第2个sheet
            new BillingStatementDetailSheet("对账明细", getTestDetailData()).exportSheet(excelWriter);
        }
    }

    @Test
    public void exportSummarySheet() {
        try (ExcelWriter excelWriter = EasyExcel.write("./testSummary.xlsx").build()) {
            new BillingStatementSummarySheet("对账统计", getTestSummaryData()).exportSheet(excelWriter);
        }
    }

    @Test
    public void exportDetailSheet() {
        try (ExcelWriter excelWriter = EasyExcel.write("./testDetail.xlsx").build()) {
            new BillingStatementDetailSheet("对账明细", getTestDetailData()).exportSheet(excelWriter);
        }
    }

    private List<BillingStatementDetailExportModel> getTestDetailData() {
        List<BillingStatementDetailExportModel> dataList = new ArrayList<>();
        String[] provinces = {"河南省", "河北省", "陕西省", "北京市", "江苏省"};
        String[] channels = {"顺丰"};
        String[] waybillNoPrefix = {"SF"};
        String[][] products = {{"顺丰特快", "填舱电标"}};
        String[] receiverNamePrefix = {"赵", "钱", "孙", "李", "王"};
        String[] receiverNameSuffix = {"一", "二", "三", "四", "五"};
        String[] status = {"待揽件", "已签收"};
        for (int i = 0; i < 20; i++) {
            BillingStatementDetailExportModel exportModel = new BillingStatementDetailExportModel();
            exportModel.setSysOrderTime(new Date());
            int channelIndex = RandomUtil.randomInt(channels.length);
            exportModel.setSysWaybillNo(waybillNoPrefix[channelIndex] + RandomUtil.randomInt(1, 10) + RandomUtil.randomString("0123456789", 12));
            exportModel.setSysTraderName("商户" + i);
            exportModel.setSysReceiverName(receiverNamePrefix[RandomUtil.randomInt(receiverNamePrefix.length)] + receiverNameSuffix[RandomUtil.randomInt(receiverNameSuffix.length)]);
            exportModel.setSysReceiverPhoneNumber(1 + RandomUtil.randomString("0123456789", 10));
            exportModel.setSysRProv(provinces[RandomUtil.randomInt(provinces.length)]);
            exportModel.setSysReceiveAddress(RandomUtil.randomString(20));
            exportModel.setSysChannelName(channels[channelIndex]);
            exportModel.setSysExpProdName(products[channelIndex][RandomUtil.randomInt(products[channelIndex].length)]);
            exportModel.setSourceTypeName("自建");
            exportModel.setWaybillStatus(status[RandomUtil.randomInt(status.length)]);
            if (!Objects.equals(exportModel.getWaybillStatus(), "待揽件")) {
                exportModel.setSysGoodsWeight(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setSysPayableFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
            }
            exportModel.setSysSendonRebackFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
            exportModel.setSysPackageFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
            exportModel.setSysFreshFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
            exportModel.setSysOthersFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
            exportModel.setSysExpressDueAmount(
                    Stream.of(exportModel.getSysPayableFee(),
                            exportModel.getSysSendonRebackFee(),
                            exportModel.getSysPackageFee(),
                            exportModel.getSysFreshFee(),
                            exportModel.getSysOthersFee()
                    ).filter(Objects::nonNull).reduce(BigDecimal::add).orElse(BigDecimal.ZERO)
            );

            exportModel.setImportOriginTime(exportModel.getSysOrderTime());
            exportModel.setImportWaybillNo(exportModel.getSysWaybillNo());
            exportModel.setImportRProv(exportModel.getSysRProv());
            exportModel.setImportExpProdName(exportModel.getSysExpProdName());
            exportModel.setImportGoodsWeight(exportModel.getSysGoodsWeight());
            exportModel.setImportPayableFee(exportModel.getSysPayableFee());
            exportModel.setImportSendonRebackFee(exportModel.getSysSendonRebackFee());
            exportModel.setImportPackageFee(exportModel.getSysPackageFee());
            exportModel.setImportFreshFee(exportModel.getSysFreshFee());
            exportModel.setImportOthersFee(exportModel.getSysOthersFee());
            exportModel.setImportExpressDueAmount(
                    Stream.of(exportModel.getImportPayableFee(),
                            exportModel.getImportSendonRebackFee(),
                            exportModel.getImportPackageFee(),
                            exportModel.getImportFreshFee(),
                            exportModel.getImportOthersFee()
                    ).filter(Objects::nonNull).reduce(BigDecimal::add).orElse(BigDecimal.ZERO)
            );
            int random = RandomUtil.randomInt(10);
            // 系统缺失
            if (random == 0) {
                exportModel.cleanSystemData();
            }
            // 快递月账单缺失
            else if (random == 1) {
                exportModel.cleanImportData();
            }
            // 目的地随机
            else if (random == 2) {
                exportModel.setImportRProv(provinces[RandomUtil.randomInt(provinces.length)]);
            }
            // 产品随机
            else if (random == 3) {
                exportModel.setImportExpProdName(products[channelIndex][RandomUtil.randomInt(products[channelIndex].length)]);
            }
            // 重量随机
            else if (random == 4) {
                exportModel.setImportGoodsWeight(RandomUtil.randomBigDecimal(new BigDecimal(5)));
            }
            // 价格随机
            else if (random == 5) {
                exportModel.setImportPayableFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportSendonRebackFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportPackageFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportFreshFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportOthersFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportExpressDueAmount(
                        Stream.of(exportModel.getImportPayableFee(),
                                exportModel.getImportSendonRebackFee(),
                                exportModel.getImportPackageFee(),
                                exportModel.getImportFreshFee(),
                                exportModel.getImportOthersFee()
                        ).filter(Objects::nonNull).reduce(BigDecimal::add).orElse(BigDecimal.ZERO)
                );
            }
            // 全随机
            else if (random == 6) {
                exportModel.setImportRProv(provinces[RandomUtil.randomInt(provinces.length)]);
                exportModel.setImportExpProdName(products[channelIndex][RandomUtil.randomInt(products[channelIndex].length)]);
                exportModel.setImportGoodsWeight(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportPayableFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportSendonRebackFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportPackageFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportFreshFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportOthersFee(RandomUtil.randomBigDecimal(new BigDecimal(5)));
                exportModel.setImportExpressDueAmount(
                        Stream.of(exportModel.getImportPayableFee(),
                                exportModel.getImportSendonRebackFee(),
                                exportModel.getImportPackageFee(),
                                exportModel.getImportFreshFee(),
                                exportModel.getImportOthersFee()
                        ).filter(Objects::nonNull).reduce(BigDecimal::add).orElse(BigDecimal.ZERO)
                );
            }
            // 手动执行diff
            exportModel.diff();
            dataList.add(exportModel);
        }
        return dataList;
    }

    private BillingStatementSummaryExportModel getTestSummaryData() {
        BillingStatementSummaryExportModel reconciliationSummaryData = new BillingStatementSummaryExportModel();
        reconciliationSummaryData.setMonth(new Date());
        reconciliationSummaryData.setDeliveryCompanyName("顺丰");
        List<BillingStatementSummaryExportModel.DataItem> itemList = new ArrayList<>();
        itemList.add(new BillingStatementSummaryExportModel.DataItem()
                .setName("快递单总量")
                .setSystem(new BigDecimal("3"))
                .setThird(new BigDecimal("4"))
                .setDiffNumber(new BigDecimal("-1"))
                .setAmountType(false)
        );
        itemList.add(new BillingStatementSummaryExportModel.DataItem()
                .setName("应付运费合计")
                .setSystem(new BigDecimal("6"))
                .setThird(new BigDecimal("5"))
                .setDiffNumber(new BigDecimal("1"))
                .setAmountType(true)
        );
        itemList.add(new BillingStatementSummaryExportModel.DataItem()
                .setName("其他增值费用合计")
                .setSystem(new BigDecimal("4"))
                .setThird(new BigDecimal("10"))
                .setDiffNumber(new BigDecimal("-6"))
                .setAmountType(true)
        );
        itemList.add(new BillingStatementSummaryExportModel.DataItem()
                .setName("应付金额合计")
                .setSystem(new BigDecimal("10"))
                .setThird(new BigDecimal("15"))
                .setDiffNumber(new BigDecimal("-5"))
                .setAmountType(true)
        );
        // 手动diff
        for (BillingStatementSummaryExportModel.DataItem item : itemList) {
            item.diff();
        }
        reconciliationSummaryData.setItemList(itemList);
        reconciliationSummaryData.setConsistentQuantity(1);
        reconciliationSummaryData.setInconsistentQuantity(2);

        return reconciliationSummaryData;
    }
}