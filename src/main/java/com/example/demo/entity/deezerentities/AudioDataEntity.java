package com.example.demo.entity.deezerentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents the information related to a track e.g. its snippet preview url etc.
@JsonIgnoreProperties(ignoreUnknown = true)
public class AudioDataEntity{

    @JsonProperty("preview")
    String preview;

    @JsonProperty("title")
    String title;

    @JsonProperty("id")
    String id;

    @JsonProperty("isrc")
    String isrc;

    @JsonProperty("album")
    AlbumEntity album;

    AudioDataEntity(){

    }

    public AudioDataEntity(String preview, String title, String id, String isrc, AlbumEntity album) {
        this.preview = preview;
        this.title = title;
        this.id = id;
        this.isrc = isrc;
        this.album = album;
    }

    public String getPreview() {
        return preview;
    }

    public void setPreview(String preview) {
        this.preview = preview;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIsrc() {
        return isrc;
    }

    public void setIsrc(String isrc) {
        this.isrc = isrc;
    }

    public AlbumEntity getAlbum() {
        return album;
    }

    public void setAlbum(AlbumEntity album) {
        this.album = album;
    }
}
