package com.example.demo.entity.lastfmentities;

import com.example.demo.entity.toDelete.ArtistBio;
import com.example.demo.entity.toDelete.ArtistImage;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents an Artists' information
@JsonIgnoreProperties(ignoreUnknown = true)
public class ArtistLastFMEntity {


    @JsonProperty("name")
    private String name;

    @JsonProperty("mbid")
    private String id;

    @JsonProperty("image")
    ArtistImage[] images;


    @JsonProperty("bio")
    ArtistBio bio;

    //temp for now
    String coverImg;

    ArtistLastFMEntity(){

    }

    public ArtistLastFMEntity(String name, String id, ArtistImage[] images, ArtistBio bio, String coverImg) {
        this.name = name;
        this.id = id;
        this.images = images;
        this.bio = bio;
        this.coverImg = coverImg;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }


    public ArtistImage[] getImages() {
        return images;
    }
    public void setImages(ArtistImage[] images) {
        this.images = images;
    }

    public ArtistBio getBio() {
        return bio;
    }

    public void setBio(ArtistBio bio) {
        this.bio = bio;
    }

    public String getCoverImg() {
        return coverImg;
    }

    public void setCoverImg(String coverImg) {
        this.coverImg = coverImg;
    }
}
