package com.qf.yuelange.archive.domain;

import java.util.ArrayList;
import java.util.List;

public class BookDef {

    private Long id;
    private Long categoryId;
    private String title;
    private String displayTitle;
    private String intro;
    private String displayIntro;
    private String cover;
    private String price;
    private int readCount;
    private String author;
    private int totalPages;
    private int maxReadablePage;
    private boolean canReadFull;
    private List<BookPageDef> pages = new ArrayList<>();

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

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public int getReadCount() {
        return readCount;
    }

    public void setReadCount(int readCount) {
        this.readCount = readCount;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getMaxReadablePage() {
        return maxReadablePage;
    }

    public void setMaxReadablePage(int maxReadablePage) {
        this.maxReadablePage = maxReadablePage;
    }

    public boolean isCanReadFull() {
        return canReadFull;
    }

    public void setCanReadFull(boolean canReadFull) {
        this.canReadFull = canReadFull;
    }

    public List<BookPageDef> getPages() {
        return pages;
    }

    public void setPages(List<BookPageDef> pages) {
        this.pages = pages;
    }
}
