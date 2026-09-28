package com.example.demo.entity.lastfmentities;

import com.fasterxml.jackson.annotation.JsonProperty;

//This class represents the result of an album search query using the LastFm API
public class ResultEntity {

    @JsonProperty("albummatches")
    private AlbumMatchesEntity albumMatches;


    public AlbumMatchesEntity getAlbumMatches() {
        return albumMatches;
    }

    public void setAlbumMatches(AlbumMatchesEntity albumMatches) {
        this.albumMatches = albumMatches;
    }
}
