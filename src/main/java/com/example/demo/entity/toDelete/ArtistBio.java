package com.example.demo.entity.toDelete;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


// Deprecated
@JsonIgnoreProperties(ignoreUnknown = true)
public class ArtistBio {

    String summary;


    ArtistBio() {
    }
    public ArtistBio(String summary) {
        this.summary = summary;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }
}
