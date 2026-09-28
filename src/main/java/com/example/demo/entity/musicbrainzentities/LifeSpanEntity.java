package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents the life-span information of an artist
public class LifeSpanEntity {

    @JsonProperty("begin")
    private String begin;

    @JsonProperty("end")
    private String end;

    @JsonProperty("ended")
    private Boolean ended;


    public LifeSpanEntity(String begin, String end, Boolean ended) {
        this.begin = begin;
        this.end = end;
        this.ended = ended;
    }

    public String getBegin() {
        return begin;
    }

    public void setBegin(String begin) {
        this.begin = begin;
    }

    public String getEnd() {
        return end;
    }

    public void setEnd(String end) {
        this.end = end;
    }

    public Boolean getEnded() {
        return ended;
    }

    public void setEnded(Boolean ended) {
        this.ended = ended;
    }
}
