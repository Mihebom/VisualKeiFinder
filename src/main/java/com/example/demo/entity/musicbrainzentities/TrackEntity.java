package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// A Class that represents a track within an album
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackEntity {


    @JsonProperty("title")
    String title;

    //MetaData of track such as isrc etc.
    @JsonProperty("recording")
    RecordingEntity recording;


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public RecordingEntity getRecording() {
        return recording;
    }

    public void setRecording(RecordingEntity recording) {
        this.recording = recording;
    }
}
