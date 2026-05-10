package com.qf.yuelange.archive.vo;

import com.qf.yuelange.mybatis.entity.ArcBookCategoryEntity;

import java.util.ArrayList;
import java.util.List;

public class CategoryTree extends ArcBookCategoryEntity {
    private List<CategoryTree> children;

    public List<CategoryTree> getChildren() {
        return children;
    }

    public void setChildren(List<CategoryTree> children) {
        this.children = children;
    }

    public void addChild(CategoryTree child) {
        if (children == null) {
            children = new ArrayList<>();
        }
        children.add(child);
    }
}
