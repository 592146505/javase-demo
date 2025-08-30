package com.roamer.javase.demo.billing;


import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.WriteTable;

import java.util.List;

/**
 * BillingStatementSheet
 *
 * @author roamer
 * @date 2024-11-03
 */
public abstract class BillingStatementSheet {
    protected String sheetName;

    public BillingStatementSheet(String sheetName) {
        this.sheetName = sheetName;
    }

    /**
     * 导出
     *
     * @param excelWriter excelWriter
     */
    public void exportSheet(ExcelWriter excelWriter) {
        // 构造sheet
        WriteSheet writeSheet = buildSheet();
        // 构造tables
        List<WriteTable> writeTables = buildTables();
        // 获取数据
        List<List<?>> writerDataList = getWriterDataList();
        for (int i = 0; i < writeTables.size(); i++) {
            // 写sheet中的table
            excelWriter.write(writerDataList.get(i), writeSheet, writeTables.get(i));
        }
    }

    /**
     * 构造sheet
     *
     * @return WriteSheet
     */
    protected WriteSheet buildSheet() {
        return EasyExcel.writerSheet(sheetName)
                .needHead(false)
                .build();
    }


    /**
     * 构造Tables
     *
     * @return List<WriteTable>
     */
    protected abstract List<WriteTable> buildTables();

    /**
     * 构造导出数据列表
     *
     * @return excelWriter
     */
    protected abstract List<List<?>> getWriterDataList();

}
