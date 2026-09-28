package com.example.demo.entity.toDelete;

import com.example.demo.entity.lastfmentities.TopArtistEntity;
import com.fasterxml.jackson.annotation.JsonProperty;

//Deprecated
public class LastFmResponseEntity {


    @JsonProperty("topartists")
    TopArtistEntity topArtists;

    LastFmResponseEntity(TopArtistEntity topArtists) {
        this.topArtists = topArtists;
    }

    public TopArtistEntity getTopArtists() {
        return topArtists;
    }
    public void setTopArtists(TopArtistEntity topArtists) {
        this.topArtists = topArtists;
    }
}
