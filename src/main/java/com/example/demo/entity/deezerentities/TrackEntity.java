package com.example.demo.entity.deezerentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents an array of information related to a track
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackEntity {

    @JsonProperty("data")
    AudioDataEntity[] data;

    public TrackEntity(AudioDataEntity[] data) {
        this.data = data;
    }

    public AudioDataEntity[] getData() {
        return data;
    }

    public void setData(AudioDataEntity[] data) {
        this.data = data;
    }
}
