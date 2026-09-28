package com.example.demo.entity.musicbrainzentities;


import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Comparator;

// A class that represents a Url related to an Artist or Release(Album)
public class URLEntity implements Comparable<URLEntity> {

    //Name of the streaming service
    String name;

    //The url
    @JsonProperty("resource")
    String resource;

    public String getResource() {
        return resource;
    }

    public void setResource(String resource) {
        this.resource = resource;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {

        if(obj instanceof URLEntity e){
            return this.name.equals(e.name);
        }

        return false;
    }

    @Override
    public int compareTo(URLEntity o) {
        return this.name.compareTo(o.name);
    }
}


