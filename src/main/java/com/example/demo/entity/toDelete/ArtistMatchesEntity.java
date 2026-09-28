package com.example.demo.entity.toDelete;

import com.example.demo.entity.musicbrainzentities.ArtistEntity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ArtistMatchesEntity {

    @JsonProperty("artist")
    private ArtistEntity[] artist;

    public ArtistMatchesEntity(ArtistEntity[] artist) {
        this.artist = artist;
    }

    public ArtistEntity[] getArtist() {
        return artist;
    }

    public void setArtist(ArtistEntity[] artist) {
        this.artist = artist;
    }
}
