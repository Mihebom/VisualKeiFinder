package com.example.demo.entity.toDelete;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// Deprecated
@JsonIgnoreProperties(ignoreUnknown = true)
public class ArtistURLEntity {

    @JsonProperty("resource")
    String resource;

    public String getResource() {
        return resource;
    }

    public void setResource(String resource) {
        this.resource = resource;
    }

    @Override
    public String toString() {
        return "ArtistURLEntity{" +
                "resource='" + resource + '\'' +
                '}';
    }
}
