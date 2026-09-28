package com.example.demo.entity.musicbrainzentities;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents a disc and an array of its tracks
@JsonIgnoreProperties(ignoreUnknown = true)
public class MediaEntity {

    @JsonProperty("tracks")
    TrackEntity[] tracks;

    public MediaEntity(TrackEntity[] tracks) {
        this.tracks = tracks;
    }

    public TrackEntity[] getTracks() {
        return tracks;
    }

    public void setTracks(TrackEntity[] tracks) {
        this.tracks = tracks;
    }
}
