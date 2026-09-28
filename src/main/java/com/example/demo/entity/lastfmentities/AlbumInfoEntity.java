package com.example.demo.entity.lastfmentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


// This class represents an albums information
@JsonIgnoreProperties(ignoreUnknown = true)
public class AlbumInfoEntity {

    @JsonProperty("title")
    String title;

    @JsonProperty("name")
    String name;


    @JsonProperty("image")
    ImageEntity[] image;

    @JsonProperty("tracks")
    TrackEntity tracks;


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ImageEntity[] getImage() {
        return image;
    }

    public void setImage(ImageEntity[] image) {
        this.image = image;
    }

    public TrackEntity getTracks() {
        return tracks;
    }

    public void setTracks(TrackEntity tracks) {
        this.tracks = tracks;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
