package com.qf.yuelange.mybatis.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ArcBookEntity {
    private Long id;
    private Long categoryId;
    private String title;
    private String displayTitle;
    private String intro;
    private String displayIntro;
    private String cover;
    private BigDecimal price;
    private Integer readCount;
    private String author;
    private Integer totalPages;
    private Integer maxReadablePage;
    private Boolean canReadFull;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDisplayTitle() {
        return displayTitle;
    }

    public void setDisplayTitle(String displayTitle) {
        this.displayTitle = displayTitle;
    }

    public String getIntro() {
        return intro;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }

    public String getDisplayIntro() {
        return displayIntro;
    }

    public void setDisplayIntro(String displayIntro) {
        this.displayIntro = displayIntro;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getReadCount() {
        return readCount;
    }

    public void setReadCount(Integer readCount) {
        this.readCount = readCount;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }

    public Integer getMaxReadablePage() {
        return maxReadablePage;
    }

    public void setMaxReadablePage(Integer maxReadablePage) {
        this.maxReadablePage = maxReadablePage;
    }

    public Boolean getCanReadFull() {
        return canReadFull;
    }

    public void setCanReadFull(Boolean canReadFull) {
        this.canReadFull = canReadFull;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}
