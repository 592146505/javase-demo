package com.roamer.javase.demo.importexcel;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.read.listener.ReadListener;
import lombok.Data;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * ImportSkipHead
 *
 * @author roamer
 * @date 2024-06-22
 */
public class ImportSkipHeadExcelRead {


    public List<DataInfo> parse(String filename) {
        List<DataInfo> dataInfos = new ArrayList<>();
        EasyExcel.read(filename, DataInfo.class, new ReadListener<DataInfo>() {
            @Override
            public void invoke(DataInfo data, AnalysisContext context) {
                dataInfos.add(data);
            }

            @Override
            public void doAfterAllAnalysed(AnalysisContext context) {

            }
        }).sheet().headRowNumber(3).doRead();

        return dataInfos;
    }


    @Data
    public static class DataInfo {
        @ExcelProperty("你")
        private String param1;
        @ExcelProperty("我")
        private String param2;
    }
}

