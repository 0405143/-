package com.qf.yuelange.archive.domain;

public class BookPageDef {

    private int pageNo;
    private String image;
    private String audio;

    public BookPageDef() {
    }

    public BookPageDef(int pageNo, String image, String audio) {
        this.pageNo = pageNo;
        this.image = image;
        this.audio = audio;
    }

    public int getPageNo() {
        return pageNo;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getAudio() {
        return audio;
    }

    public void setAudio(String audio) {
        this.audio = audio;
    }
}
