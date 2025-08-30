package com.roamer.javase.demo.billing;

import cn.hutool.core.util.RandomUtil;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class BillingStatementExportUtilTest {

    @Test
    public void export() {
        List<BillingStatementDetailInfo> detailInfos = getTestDetailData();

        BillingStatementExportUtil.export("./test.xlsx", new Date(), "顺丰", detailInfos);
    }



    private List<BillingStatementDetailInfo> getTestDetailData() {
        List<BillingStatementDetailInfo> dataList = new ArrayList<>();
        String[] provinces = {"河南省", "河北省", "陕西省", "北京市", "江苏省"};
        String[] channels = {"顺丰"};
        String[] waybillNoPrefix = {"SF"};
        String[][] products = {{"顺丰特快", "填舱电标"}};
        String[] receiverNamePrefix = {"赵", "钱", "孙", "李", "王"};
        String[] receiverNameSuffix = {"一", "二", "三", "四", "五"};
        String[] status = {"待揽件", "已签收"};
        for (int i = 0; i < 5000; i++) {
            BillingStatementDetailInfo exportModel = new BillingStatementDetailInfo();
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

            int random = RandomUtil.randomInt(10);
            // 系统缺失
            if (random == 0) {
                exportModel.setSysOrderTime(null);
                exportModel.setSysWaybillNo(null);
                exportModel.setSysTraderName(null);
                exportModel.setSysReceiverName(null);
                exportModel.setSysReceiverPhoneNumber(null);
                exportModel.setSysRProv(null);
                exportModel.setSysReceiveAddress(null);
                exportModel.setSysChannelName(null);
                exportModel.setSysExpProdName(null);
                exportModel.setSourceTypeName(null);
                exportModel.setWaybillStatus(null);
                exportModel.setSysGoodsWeight(null);
                exportModel.setSysPayableFee(null);
                exportModel.setSysSendonRebackFee(null);
                exportModel.setSysPackageFee(null);
                exportModel.setSysFreshFee(null);
                exportModel.setSysOthersFee(null);
            }
            // 快递月账单缺失
            else if (random == 1) {
                exportModel.setImportOriginTime(null);
                exportModel.setImportWaybillNo(null);
                exportModel.setImportRProv(null);
                exportModel.setImportExpProdName(null);
                exportModel.setImportGoodsWeight(null);
                exportModel.setImportPayableFee(null);
                exportModel.setImportSendonRebackFee(null);
                exportModel.setImportPackageFee(null);
                exportModel.setImportFreshFee(null);
                exportModel.setImportOthersFee(null);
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
            }
            dataList.add(exportModel);
        }
        return dataList;
    }
}