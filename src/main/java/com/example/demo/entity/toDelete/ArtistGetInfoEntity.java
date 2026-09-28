package com.example.demo.entity.toDelete;

import com.example.demo.entity.musicbrainzentities.ArtistEntity;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ArtistGetInfoEntity {

    @JsonProperty("artist")
    ArtistEntity artist;

    ArtistGetInfoEntity(ArtistEntity artist) {
        this.artist = artist;
    }
    public ArtistEntity getArtist() {
        return artist;
    }
    public void setArtist(ArtistEntity artist) {
        this.artist = artist;
    }

}
