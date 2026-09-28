package com.example.demo.entity.lastfmentities;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.sound.midi.Track;

// This class represents an array of tracks and their accompanying information
public class TrackEntity {

    @JsonProperty("track")
    private TrackInfoEntity[] track;

    public TrackInfoEntity[] getTrack() {
        return track;
    }

    public void setTrack(TrackInfoEntity[] track) {
        this.track = track;
    }
}
