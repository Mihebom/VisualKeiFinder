package com.example.demo.entity.lastfmentities;

import com.example.demo.entity.musicbrainzentities.ArtistEntity;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents an array of top artists within a genre
public class TopArtistEntity {

    @JsonProperty("artist")
    ArtistLastFMEntity[] artistLastFMEntity;

    public TopArtistEntity(ArtistLastFMEntity[] artistLastFMEntity) {
        this.artistLastFMEntity = artistLastFMEntity;
    }

    public ArtistLastFMEntity[] getArtistLastFMEntity() {
        return artistLastFMEntity;
    }

    public void setArtistLastFMEntity(ArtistLastFMEntity[] artistLastFMEntity) {
        this.artistLastFMEntity = artistLastFMEntity;
    }
}
