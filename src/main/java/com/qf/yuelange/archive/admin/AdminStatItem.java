package com.qf.yuelange.archive.admin;

import java.io.Serializable;

/** 图表用 name / value 序列（与 ECharts 数据项一致）。 */
public class AdminStatItem implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private long value;

    public AdminStatItem() {
    }

    public AdminStatItem(String name, long value) {
        this.name = name;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getValue() {
        return value;
    }

    public void setValue(long value) {
        this.value = value;
    }
}
