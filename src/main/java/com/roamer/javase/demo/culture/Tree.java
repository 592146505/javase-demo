package com.roamer.javase.demo.culture;

import lombok.Data;

import java.io.Serializable;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Tree
 *
 * @author roamer
 * @date 2024-04-15
 */
@Data
public class Tree<ID extends Serializable, T extends Tree.NodeData<ID>> {

    private Map<ID, TreeNode<T>> nodeMap = new HashMap<>();
    private Map<ID, List<TreeNode<T>>> childMaps = new HashMap<>();
    private ID rootId;

    /**
     * 保留给反序列用
     */
    public Tree() {
    }

    public Tree(Collection<T> items, ID rootId) {
        this.rootId = rootId;
        List<TreeNode<T>> nodes = items.stream()
                .map(item -> {
                    TreeNode<T> node = new TreeNode<>();
                    node.setData(item);
                    return node;
                }).collect(Collectors.toList());
        for (TreeNode<T> node : nodes) {
            List<TreeNode<T>> childNodes = this.childMaps.computeIfAbsent(node.getData().getParentId(), k -> new ArrayList<>());
            childNodes.add(node);
        }
        this.nodeMap = nodes.stream()
                .collect(Collectors.toMap(item -> item.getData().getId(), Function.identity()));
        // 构建树结构
        buildTree(rootId, childMaps, nodeMap);
    }

    private void buildTree(ID nodeId, Map<ID, List<TreeNode<T>>> childMaps, Map<ID, TreeNode<T>> map) {
        TreeNode<T> node = map.get(nodeId);
        // 找到子级
        List<TreeNode<T>> childNodes = childMaps.getOrDefault(nodeId, Collections.emptyList());
        if (node != null) {
            node.setChildNodes(childNodes);
        }
        childNodes.forEach(child -> {
            buildTree(child.data.getId(), childMaps, map);
        });
    }


    public T find(ID id) {
        return nodeMap.get(id).data;
    }
    

    @Data
    public static class TreeNode<T> {
        private T data;
        private List<TreeNode<T>> childNodes;
    }

    public interface NodeData<ID extends Serializable> {
        ID getId();

        ID getParentId();
    }
}
