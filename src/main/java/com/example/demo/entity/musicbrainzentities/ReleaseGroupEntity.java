package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;
import java.util.Comparator;


// A class that represents a group of releases related to an album i.e. all the different releases (e.g. country of release) of an album contained within a group
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReleaseGroupEntity implements Comparable<ReleaseGroupEntity> {

    @JsonProperty("title")
    private String title;

    @JsonProperty("id")
    private String id;

    @JsonProperty("first-release-date")
    String releaseDate;

    @JsonProperty("releases")
    ReleaseEntity[] releases;

    String coverUrl = "";

    public ReleaseGroupEntity(String title, String id, String releaseDate, ReleaseEntity[] releases, String coverUrl) {
        this.title = title;
        this.id = id;
        this.releaseDate = releaseDate;
        this.releases = releases;
        this.coverUrl = coverUrl;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public ReleaseEntity[] getReleases() {
        return releases;
    }

    public void setReleases(ReleaseEntity[] releases) {
        this.releases = releases;
    }

    public String getCoverUrl() {
        return coverUrl;
    }

    public void setCoverUrl(String coverUrl) {
        this.coverUrl = coverUrl;
    }

    @Override
    public String toString() {
        return "ReleaseGroupEntity{" +
                "title='" + title + '\'' +
                ", id='" + id + '\'' +
                ", releaseDate='" + releaseDate + '\'' +
                '}';
    }



    @Override
    public int compareTo(ReleaseGroupEntity o) {

        //pushes null items to back of array (null = albums with no release date data)
        if(this.getReleaseDate() == null){
            return 1;
        } else if (o.getReleaseDate() == null) {
            return -1;
        } else {
            //Reverse order so newer albums show first
            return -(this.getReleaseDate().compareTo(o.getReleaseDate()));
        }


    }
}
