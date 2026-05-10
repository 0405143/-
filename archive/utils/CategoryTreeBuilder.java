package com.qf.yuelange.archive.utils;

import com.qf.yuelange.archive.vo.CategoryTree;
import com.qf.yuelange.mybatis.entity.ArcBookCategoryEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CategoryTreeBuilder {

    /**
     * 构建分类树结构
     * @param categories 所有分类列表
     * @return 树状结构的分类列表
     */
    public static List<CategoryTree> buildTree(List<ArcBookCategoryEntity> categories) {
        // 1. 构建分类ID到分类树节点的映射
        Map<Long, CategoryTree> categoryMap = new HashMap<>();
        for (ArcBookCategoryEntity category : categories) {
            CategoryTree treeNode = new CategoryTree();
            // 复制属性
            treeNode.setId(category.getId());
            treeNode.setName(category.getName());
            treeNode.setImage(category.getImage());
            treeNode.setBanner(category.getBanner());
            treeNode.setSort(category.getSort());
            treeNode.setStatus(category.getStatus());
            treeNode.setPid(category.getPid());
            treeNode.setCreateTime(category.getCreateTime());
            treeNode.setUpdateTime(category.getUpdateTime());
            categoryMap.put(category.getId(), treeNode);
        }

        // 2. 构建树结构
        List<CategoryTree> rootNodes = new ArrayList<>();
        for (ArcBookCategoryEntity category : categories) {
            Long pid = category.getPid();
            if (pid == null || pid == 0) {
                // 根节点
                rootNodes.add(categoryMap.get(category.getId()));
            } else {
                // 子节点，添加到父节点的children列表
                CategoryTree parentNode = categoryMap.get(pid);
                if (parentNode != null) {
                    parentNode.addChild(categoryMap.get(category.getId()));
                }
            }
        }

        return rootNodes;
    }
}
