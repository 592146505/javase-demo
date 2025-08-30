package com.roamer.javase.demo.billing;

import com.alibaba.excel.annotation.ExcelIgnore;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

/**
 * BillingStatementSummaryExportModel
 *
 * @author roamer
 * @date 2024-11-03
 */
@Accessors(chain = true)
@Data
public class BillingStatementSummaryExportModel {

    /**
     * 对账月份
     */
    private Date month;

    /**
     * 快递公司名称
     */
    private String deliveryCompanyName;

    /**
     * 数据项
     */
    private List<DataItem> itemList;

    /**
     * 一致数量
     */
    private int consistentQuantity;

    /**
     * 不一致数量
     */
    private int inconsistentQuantity;


    @Accessors(chain = true)
    @Data
    public static class DataItem {

        /**
         * 名称
         */
        private String name;

        /**
         * 系统数据
         */
        private BigDecimal system;

        /**
         * 三方数据
         */
        private BigDecimal third;

        /**
         * 差额
         */
        private BigDecimal diffNumber;

        /**
         * 是否金额类型
         */
        @ExcelIgnore
        private boolean amountType;

        /**
         * 不一致的列
         */
        @ExcelIgnore
        private Set<Integer> diffColumns;

        public void diff() {
            Set<Integer> diffColumns = new HashSet<>();
            if (!Objects.equals(system, third)) {
                diffColumns.add(3);
                setDiffColumns(diffColumns);
            }
        }

        public BigDecimal getSystem() {
            return Optional.ofNullable(system).orElse(BigDecimal.ZERO);
        }

        public BigDecimal getThird() {
            return Optional.ofNullable(third).orElse(BigDecimal.ZERO);
        }
    }


    @Getter
    @NoArgsConstructor
    public static class Accumulator {

        /**
         * 系统数据-总单量
         */
        private int sysQuantity;

        /**
         * 快递方数据-总单量
         */
        private int importQuantity;

        /**
         * 系统数据-应付运费合计
         */
        private BigDecimal sysPayableFee = BigDecimal.ZERO;

        /**
         * 快递方数据-应付运费合计
         */
        private BigDecimal importPayableFee = BigDecimal.ZERO;

        /**
         * 系统数据-其他增值费用合计
         */
        private BigDecimal sysAllOtherCost = BigDecimal.ZERO;

        /**
         * 快递方数据-其他增值费用合计
         */
        private BigDecimal importAllOtherCost = BigDecimal.ZERO;

        /**
         * 一致数量
         */
        private int consistentQuantity;

        /**
         * 不一致数量
         */
        private int inconsistentQuantity;

        public BigDecimal getSysExpressDueAmount() {
            return getSysPayableFee().add(getSysAllOtherCost());
        }

        public BigDecimal getImportExpressDueAmount() {
            return getImportPayableFee().add(getImportAllOtherCost());
        }

        public void addSysQuantity() {
            this.sysQuantity++;
        }

        public void addImportQuantity() {
            this.importQuantity++;
        }

        public void addSysPayableFee(BigDecimal fee) {
            if (fee != null) {
                this.sysPayableFee = this.sysPayableFee.add(fee);
            }
        }

        public void addImportPayableFee(BigDecimal fee) {
            if (fee != null) {
                this.importPayableFee = this.importPayableFee.add(fee);
            }
        }

        public void addSysAllOtherCost(BigDecimal cost) {
            if (cost != null) {
                this.sysAllOtherCost = this.sysAllOtherCost.add(cost);
            }
        }

        public void addImportAllOtherCost(BigDecimal cost) {
            if (cost != null) {
                this.importAllOtherCost = this.importAllOtherCost.add(cost);
            }
        }

        public void addConsistentQuantity() {
            this.consistentQuantity++;
        }

        public void addInconsistentQuantity() {
            this.inconsistentQuantity++;
        }
    }

}
