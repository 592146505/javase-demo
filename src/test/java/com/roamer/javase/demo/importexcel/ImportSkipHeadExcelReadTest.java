package com.roamer.javase.demo.importexcel;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ImportSkipHeadExcelReadTest {

    @Test
    void parse() {
        ImportSkipHeadExcelRead importSkipHeadExcelRead = new ImportSkipHeadExcelRead();
        List<ImportSkipHeadExcelRead.DataInfo> list = importSkipHeadExcelRead.parse("/Users/wangshichang/Workspace/demo/javase-demo/src/test/resources/工作簿1.xlsx");
        assertEquals(list.size(), 2);
    }
}