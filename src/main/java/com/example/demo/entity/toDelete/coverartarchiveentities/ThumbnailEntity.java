package com.example.demo.entity.toDelete.coverartarchiveentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

//deprecated
@JsonIgnoreProperties(ignoreUnknown = true)
public class ThumbnailEntity {

    @JsonProperty("small")
    String small250;

    public ThumbnailEntity(String small250) {
        this.small250 = small250;
    }

    public String getSmall250() {
        return small250;
    }

    public void setSmall250(String small250) {
        this.small250 = small250;
    }
}
