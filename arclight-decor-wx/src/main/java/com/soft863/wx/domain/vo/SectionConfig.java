package com.soft863.wx.domain.vo;

import java.util.Objects;

public class SectionConfig {
    private final String itemCode;
    private final int startRow;

    public SectionConfig(String itemCode, int startRow) {
        this.itemCode = itemCode;
        this.startRow = startRow;
    }

    // Getters
    public String getItemCode() {
        return itemCode;
    }

    public int getStartRow() {
        return startRow;
    }

    // 可选：自动生成 equals/hashCode/toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SectionConfig that = (SectionConfig) o;
        return startRow == that.startRow && Objects.equals(itemCode, that.itemCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(itemCode, startRow);
    }

    @Override
    public String toString() {
        return "SectionConfig{" +
                "itemCode='" + itemCode + '\'' +
                ", startRow=" + startRow +
                '}';
    }
}
