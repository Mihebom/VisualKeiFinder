package com.example.demo.entity.lastfmentities;

import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents a url to the cover of an album
public class ImageEntity {

    @JsonProperty("size")
    String size;

    @JsonProperty("#text")
    String url;

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
