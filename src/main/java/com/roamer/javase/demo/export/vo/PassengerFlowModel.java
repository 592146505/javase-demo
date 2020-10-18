package com.roamer.javase.demo.export.vo;

import cn.hutool.core.bean.BeanUtil;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 客流
 *
 * @author roamer
 * @version v1.0
 * @date 2020/5/5 16:51
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PassengerFlowModel extends ExportModel {
    private static final long serialVersionUID = -5624602772284207224L;

    @Override
    public Map<String, String> getExportHeaderAlias() {
        Map<String, String> map = new LinkedHashMap<>(5);
        map.put("project", "项目名称");
        map.put("date", "日期");
        map.put("time", "时间");
        map.put("deviceName", "设备名称");
        map.put("numberOfPeople", "滞留人数");
        return map;
    }


    @Override
    public List<int[]> getMergedRegion() {
        List<int[]> list = new ArrayList<>();
        list.add(new int[]{2, Math.max(dataItems.size() + 2 - 1, 2), 0, 0, 1});
        list.add(new int[]{2, Math.max(dataItems.size() + 2 - 1, 2), 1, 1, 0});
        return list;
    }

    @Override
    public String getExportTitle() {
        return "多维度数据分析--客流";
    }


    @EqualsAndHashCode(callSuper = true)
    @Data
    public static class PassengerFlowItem extends AbstractDataItem {

        private static final long serialVersionUID = -5934355927198724252L;
        /**
         * 滞留人数
         */
        private Integer numberOfPeople;

        @Override
        protected Map<String, Object> getDataMap() {
            return BeanUtil.beanToMap(this);
        }
    }
}
