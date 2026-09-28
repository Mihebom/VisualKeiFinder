package com.example.demo.entity.toDelete;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ResultsEntity {

    @JsonProperty("artistmatches")
    ArtistMatchesEntity artistMatchesEntity;

    ResultsEntity(ArtistMatchesEntity artistMatchesEntity) {
        this.artistMatchesEntity = artistMatchesEntity;
    }

    public ArtistMatchesEntity getArtistMatchesEntity() {
        return artistMatchesEntity;
    }

    public void setArtistMatchesEntity(ArtistMatchesEntity artistMatchesEntity) {
        this.artistMatchesEntity = artistMatchesEntity;
    }

}
