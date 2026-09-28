package com.example.demo.entity.toDelete;

import com.example.demo.entity.toDelete.coverartarchiveentities.ImageEntity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

//deprecated
@JsonIgnoreProperties(ignoreUnknown = true)
public class ImageDataEntity {

    @JsonProperty("images")
    ImageEntity[] images;


    public ImageDataEntity(ImageEntity[] images) {
        this.images = images;
    }

    public ImageEntity[] getImages() {
        return images;
    }

    public void setImages(ImageEntity[] images) {
        this.images = images;
    }
}
