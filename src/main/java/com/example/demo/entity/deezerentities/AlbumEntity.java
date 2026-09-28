package com.example.demo.entity.deezerentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents the information related to an album
@JsonIgnoreProperties(ignoreUnknown = true)
public class AlbumEntity {

    @JsonProperty("id")
    public String id;

    @JsonProperty("title")
    String title;

    @JsonProperty("cover_big")
    String cover_big;

    AlbumEntity(){

    }

    public AlbumEntity(String id, String title, String cover_big) {
        this.id = id;
        this.title = title;
        this.cover_big = cover_big;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCover_big() {
        return cover_big;
    }

    public void setCover_big(String cover_big) {
        this.cover_big = cover_big;
    }
}
