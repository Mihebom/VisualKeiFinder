package com.example.demo.entity.musicbrainzentities;


import com.fasterxml.jackson.annotation.JsonProperty;

// A class that represents resources related to an artist such as URLs
public class RelationEntity {

    //The source url i.e. describes the url for example whether it is a spotify link etc.
    @JsonProperty("source-credit")
    String sourceCredit;

    @JsonProperty("url")
    URLEntity url;


    public String getSourceCredit() {
        return sourceCredit;
    }

    public void setSourceCredit(String sourceCredit) {
        this.sourceCredit = sourceCredit;
    }

    public URLEntity getUrl() {
        return url;
    }

    public void setUrl(URLEntity url) {
        this.url = url;
    }
}
