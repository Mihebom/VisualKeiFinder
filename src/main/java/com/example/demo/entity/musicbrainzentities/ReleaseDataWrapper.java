package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

// Wrapper for all entities related to releases
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReleaseDataWrapper {

    @JsonProperty("count")
    public Integer count;

    @JsonProperty("release-groups")
    ReleaseGroupEntity[] releases;

    @JsonProperty("media")
    MediaEntity[] media;

    @JsonProperty("recordings")
    RecordingEntity[] recordings;

    //Temp for testing
    @JsonProperty("releases")
    ReleaseEntity[] releaseItems;



    public ReleaseDataWrapper(Integer count, ReleaseGroupEntity[] releases, MediaEntity[] media, RecordingEntity[] recordings, ReleaseEntity[] releaseItems) {
        this.count = count;
        this.releases = releases;
        this.media = media;
        this.recordings = recordings;
        this.releaseItems = releaseItems;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public ReleaseGroupEntity[] getReleaseGroups() {
        return releases;
    }

    public void setReleases(ReleaseGroupEntity[] releases) {
        this.releases = releases;
    }

    public MediaEntity[] getMedia() {
        return media;
    }

    public void setMedia(MediaEntity[] media) {
        this.media = media;
    }

    public RecordingEntity[] getRecordings() {
        return recordings;
    }

    public void setRecordings(RecordingEntity[] recordings) {
        this.recordings = recordings;
    }

    public ReleaseEntity[] getReleaseItems() {
        return releaseItems;
    }
    public void setReleaseItems(ReleaseEntity[] releaseItems) {
        this.releaseItems = releaseItems;
    }

}

