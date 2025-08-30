package com.roamer.javase.demo.culture;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TreeTest {

    @Test
    void find() {
        Tree<Integer, TData> s = new Tree<>(testData(), null);
        s.find(6);
    }

    List<TData> testData() {
        List<TData> datas = new ArrayList<>();
        datas.add(TData.builder().id(1).name("1").build());
        datas.add(TData.builder().id(2).name("2").build());
        datas.add(TData.builder().id(3).parentId(2).name("3").build());
        datas.add(TData.builder().id(4).parentId(2).name("4").build());
        datas.add(TData.builder().id(5).parentId(1).name("5").build());
        datas.add(TData.builder().id(6).parentId(5).name("6").build());
        datas.add(TData.builder().id(7).parentId(3).name("7").build());
        return datas;
    }

    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Data
    static class TData implements Tree.NodeData<Integer> {
        private Integer id;
        private Integer parentId;
        private String name;

        @Override
        public Integer getId() {
            return id;
        }

        @Override
        public Integer getParentId() {
            return parentId;
        }
    }
}