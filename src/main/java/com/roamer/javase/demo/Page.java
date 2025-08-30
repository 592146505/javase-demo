package com.roamer.javase.demo;

import lombok.Data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Page {
    public static void main(String[] args) {
        int virtualSize = 5;
        int months = 12;
        for (int virtualPage = 1; virtualPage < 30; virtualPage++) {
            // 前一页溢出数量
            int preOverflow = preOverflow(months, virtualPage, virtualSize);
            int limit = limit(months, virtualSize, preOverflow);
            int offset = offset(months, virtualPage, virtualSize);
            System.out.printf("虚拟页[%s:%s] 月份份数:%s limit %s offset %s\n", virtualPage, virtualSize, months, limit, offset);
            PageInfo<String> pageInfo = query(offset, limit);
            System.out.printf("原始:%s\n", pageInfo);
            pageInfo = split(pageInfo, months, virtualSize, preOverflow);
            System.out.printf("分割后:%s\n", pageInfo);
        }

    }

    public static int limit(int months, int virtualSize, int preOverflow) {
        // 溢出足够，则无需翻页
        if (preOverflow >= virtualSize) {
            return 1;
        }
        int base = virtualSize / months;
        if (preOverflow + months * base < virtualSize) {
            return preOverflow == 0 ? base + 1 : base + 2;
        }
        return preOverflow == 0 ? base : base + 1;
    }

    public static int preOverflow(int months, int virtualPage, int virtualSize) {
        // 前一页溢出数量
        int preOverflow = 0;
        if ((virtualPage - 1) * virtualSize % months != 0) {
            preOverflow = ((((virtualPage - 1) * virtualSize) / months + 1) * months) - ((virtualPage - 1) * virtualSize);
        }
        return preOverflow;
    }

    public static int offset(int months, int virtualPage, int virtualSize) {
        return (virtualPage - 1) * virtualSize / months;
    }

    public static PageInfo<String> split(PageInfo<String> oldPage, int months, int virtualSize, int preOverflow) {
        PageInfo<String> pageInfo = new PageInfo<>();
        List<String> olds = oldPage.getItems();
        List<String> items = new ArrayList<>(olds.size());
        for (int i = 0; i < olds.size(); i++) {
            int j = 0;
            if (i == 0 && preOverflow > 0) {
                j = months - preOverflow;
            }
            for (; j < months && items.size() < virtualSize; j++) {
                items.add(olds.get(i) + (j + 1));
            }
        }
        pageInfo.setTotalCount(oldPage.getTotalCount() * months);
        pageInfo.setItems(items);
        return pageInfo;
    }

    static List<String> dataList = Arrays.asList("张三", "王五", "赵六", "小明", "小丽", "小刘", "小王");

    public static PageInfo<String> query(int offset, int limit) {
        PageInfo<String> page = new PageInfo<>();
        List<String> items = new ArrayList<>(limit);
        for (int i = offset; i < dataList.size() && items.size() < limit; i++) {
            items.add(dataList.get(i));
        }
        page.setTotalCount(dataList.size());
        page.setItems(items);
        return page;
    }


    @Data
    public static class PageInfo<T> {
        private List<T> items;
        private int totalCount;
    }


}