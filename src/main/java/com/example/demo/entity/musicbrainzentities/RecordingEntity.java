package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonProperty;



// A Class that represents all information related to a track such as the release(album) it belongs to, its ISRC etc.
public class RecordingEntity {

    @JsonProperty("id")
    private String id;

    @JsonProperty("releases")
    private ReleaseEntity[] releases;

    @JsonProperty("isrcs")
    private String[] isrcs;


    public RecordingEntity(String id, ReleaseEntity[] releases, String[] isrcs) {
        this.id = id;
        this.releases = releases;
        this.isrcs = isrcs;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public ReleaseEntity[] getReleases() {
        return releases;
    }

    public void setReleases(ReleaseEntity[] releases) {
        this.releases = releases;
    }

    public String[] getIsrcs() {
        return isrcs;
    }

    public void setIsrcs(String[] isrcs) {
        this.isrcs = isrcs;
    }
}
