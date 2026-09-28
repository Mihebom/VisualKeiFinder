package com.example.demo.entity.toDelete;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ArtistImage {


    @JsonProperty("#text")
    String img;

    @JsonProperty("size")
    String size;

    ArtistImage() {

    }

    ArtistImage(String img, String size) {
        this.img = img;
        this.size = size;
    }

    public String getImg() {
        return img;
    }
    public void setImg(String img) {
        this.img = img;
    }
    public String getSize() {
        return size;
    }
    public void setSize(String size) {
        this.size = size;
    }


}
