package com.example.demo.entity.lastfmentities;

import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents an array of artists similar to a given artist
public class SimilarArtistEntity {

    @JsonProperty("artist")
    ArtistLastFMEntity[] artists;

    public SimilarArtistEntity(ArtistLastFMEntity[] artists) {
        this.artists = artists;
    }

    public ArtistLastFMEntity[] getArtists() {
        return artists;
    }

    public void setArtists(ArtistLastFMEntity[] artists) {
        this.artists = artists;
    }
}
