package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;


// A Class that represents information related to an Album or Single
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReleaseEntity {


    @JsonProperty("id")
    String id;

    @JsonProperty("title")
    String title;

    @JsonProperty("date")
    String date;

    //For top tracks to find release-group a track belongs to
    @JsonProperty("release-group")
    ReleaseGroupEntity releaseGroup;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public ReleaseGroupEntity getReleaseGroup() {
        return releaseGroup;
    }

    public void setReleaseGroup(ReleaseGroupEntity releaseGroup) {
        this.releaseGroup = releaseGroup;
    }

    @Override
    public String toString() {
        return "ReleaseEntity{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", date='" + date + '\'' +
                ", releaseGroup=" + releaseGroup +
                '}';
    }
}
