package com.roamer.javase.demo.promotion.mutex;

import com.roamer.javase.demo.promotion.PromotionType;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 活动互斥关系图
 *
 * @author roamer
 * @date 2024-05-14
 */
public class PromotionMutexGraph {

    private final Map<PromotionType, List<PromotionType>> adjList;

    public PromotionMutexGraph() {
        this.adjList = new HashMap<>();
    }

    /**
     * 添加活动
     *
     * @param activity 活动
     */
    public void addActivity(PromotionType activity) {
        adjList.putIfAbsent(activity, new ArrayList<>());
    }

    /**
     * 添加互斥关系
     *
     * @param activity1 活动1
     * @param activity2 活动2
     */
    public void addMutexRelation(PromotionType activity1, PromotionType activity2) {
        addActivity(activity1);
        addActivity(activity2);
        adjList.get(activity1).add(activity2);
        adjList.get(activity2).add(activity1);
    }

    /**
     * 移除活动
     *
     * @param activity 活动
     */
    public void removeActivity(PromotionType activity) {
        if (adjList.containsKey(activity)) {
            for (PromotionType neighbor : adjList.get(activity)) {
                adjList.get(neighbor).remove(activity);
            }
            adjList.remove(activity);
        }
    }

    /**
     * 移除互斥关系
     *
     * @param activity1 活动1
     * @param activity2 活动2
     */
    public void removeMutexRelation(PromotionType activity1, PromotionType activity2) {
        if (adjList.containsKey(activity1)) {
            adjList.get(activity1).remove(activity2);
        }
        if (adjList.containsKey(activity2)) {
            adjList.get(activity2).remove(activity1);
        }
    }

    /**
     * 检查活动是否存在
     *
     * @param activity 活动
     * @return true 存在
     */
    public boolean hasActivity(PromotionType activity) {
        return adjList.containsKey(activity);
    }

    /**
     * 检查两个活动是否互斥
     *
     * @param activity1 活动1
     * @param activity2 活动2
     * @return true 互斥
     */
    public boolean areMutex(PromotionType activity1, PromotionType activity2) {
        return adjList.containsKey(activity1) && adjList.get(activity1).contains(activity2);
    }

    /**
     * 获取所有活动
     *
     * @return 活动列表
     */
    public List<PromotionType> getActivities() {
        return new ArrayList<>(adjList.keySet());
    }

    /**
     * 获取与指定活动互斥的所有活动
     *
     * @param activity 活动
     * @return 互斥的所有活动
     */
    public List<PromotionType> getMutexActivities(PromotionType activity) {
        return adjList.getOrDefault(activity, new ArrayList<>());
    }
}
