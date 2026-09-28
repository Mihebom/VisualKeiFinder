package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// A Class that represents the tags(or genre) an artist belongs to
@JsonIgnoreProperties(ignoreUnknown = true)
public class TagsEntity {

    @JsonProperty("name")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
