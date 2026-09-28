package com.example.demo.entity.lastfmentities;

import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents an array of an artists' top tracks
public class TopTrackEntity {

    @JsonProperty("track")
    TrackInfoEntity[] topTracks;

    public TopTrackEntity(TrackInfoEntity[] topTracks) {
        this.topTracks = topTracks;
    }

    public TrackInfoEntity[] getTopTracks() {
        return topTracks;
    }

    public void setTopTracks(TrackInfoEntity[] topTracks) {
        this.topTracks = topTracks;
    }
}
