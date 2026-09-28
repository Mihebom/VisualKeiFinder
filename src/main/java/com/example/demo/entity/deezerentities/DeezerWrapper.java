package com.example.demo.entity.deezerentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// Wrapper for all track related entities
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeezerWrapper {

    @JsonProperty("data")
    public AudioDataEntity[] data;

    @JsonProperty("tracks")
    TrackEntity tracks;

    public AudioDataEntity[] getData() {
        return data;
    }

    public void setData(AudioDataEntity[] data) {
        this.data = data;
    }

    public TrackEntity getTracks() {
        return tracks;
    }

    public void setTracks(TrackEntity tracks) {
        this.tracks = tracks;
    }
}
