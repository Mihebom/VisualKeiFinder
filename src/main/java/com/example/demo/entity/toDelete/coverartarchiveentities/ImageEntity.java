package com.example.demo.entity.toDelete.coverartarchiveentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

//deprecated
@JsonIgnoreProperties(ignoreUnknown = true)
public class ImageEntity {



    @JsonProperty("thumbnails")
    ThumbnailEntity thumbnails;

    public ImageEntity(ThumbnailEntity thumbnails) {

        this.thumbnails = thumbnails;
    }

    public ThumbnailEntity getThumbnails() {
        return thumbnails;
    }

    public void setThumbnails(ThumbnailEntity thumbnails) {
        this.thumbnails = thumbnails;
    }

}
