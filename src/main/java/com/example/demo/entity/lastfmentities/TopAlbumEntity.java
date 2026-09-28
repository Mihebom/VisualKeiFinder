package com.example.demo.entity.lastfmentities;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

//Used to retrieve an array of the top 5 albums of an artist, to use its cover for artist cover images in search result
@JsonIgnoreProperties(ignoreUnknown = true)
public class TopAlbumEntity {

    @JsonProperty("album")
    AlbumInfoEntity[] albums;
    public AlbumInfoEntity[] getAlbums() {
        return albums;
    }
    public void setAlbums(AlbumInfoEntity[] albums) {
        this.albums = albums;
    }
}

