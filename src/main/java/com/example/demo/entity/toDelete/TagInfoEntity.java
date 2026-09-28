package com.example.demo.entity.toDelete;

import com.example.demo.entity.musicbrainzentities.TagsEntity;
import com.fasterxml.jackson.annotation.JsonProperty;

public class TagInfoEntity {

    @JsonProperty("tag")
    private TagsEntity[] tags;

    TagInfoEntity(TagsEntity[] tags) {
        this.tags = tags;
    }

    public TagsEntity[] getTags() {
        return tags;
    }
    public void setTags(TagsEntity[] tags) {
        this.tags = tags;
    }
}
