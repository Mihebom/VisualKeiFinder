package com.example.demo.entity.lastfmentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents an array of albums that match an artist
// Used to supply a random cover image for the artists page
@JsonIgnoreProperties(ignoreUnknown = true)
public class AlbumMatchesEntity {


    @JsonProperty("album")
    private AlbumInfoEntity[]  albums;


    public AlbumInfoEntity[] getAlbums() {
        return albums;
    }

    public void setAlbums(AlbumInfoEntity[] albums) {
        this.albums = albums;
    }
}
