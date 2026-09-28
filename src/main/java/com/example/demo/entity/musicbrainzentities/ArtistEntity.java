package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

//A Class that represents an Artists' information
@JsonIgnoreProperties(ignoreUnknown = true)
public class ArtistEntity  {



    //later check for hiraganayo
    @JsonProperty("name")
    private String name;

    @JsonProperty("id")
    private String id;

    private String image;

    @JsonProperty("tags")
    private TagsEntity[] tags;


    @JsonProperty("life-span")
    private LifeSpanEntity lifeSpan;


    public ArtistEntity(String name, String id, String image, TagsEntity[] tags, LifeSpanEntity lifeSpan) {
        this.name = name;
        this.id = id;
        this.image = image;
        this.tags = tags;
        this.lifeSpan = lifeSpan;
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

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public TagsEntity[] getTags() {
        return tags;
    }

    public void setTags(TagsEntity[] tags) {
        this.tags = tags;
    }

    public LifeSpanEntity getLifeSpan() {
        return lifeSpan;
    }

    public void setLifeSpan(LifeSpanEntity lifeSpan) {
        this.lifeSpan = lifeSpan;
    }

    @Override
    public String toString() {
        return "ArtistEntity{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                '}';
    }
}
