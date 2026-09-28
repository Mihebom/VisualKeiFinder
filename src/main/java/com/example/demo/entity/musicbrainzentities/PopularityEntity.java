package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents the popularity information related to an artist
@JsonIgnoreProperties(ignoreUnknown = true)
public class PopularityEntity implements Comparable<PopularityEntity>{


    @JsonProperty("artist_mbid")
    private String artist_mbid;

    @JsonProperty("total_listen_count")
    private Long total_listen_count;

    public String getArtist_mbid() {
        return artist_mbid;
    }

    public void setArtist_mbid(String artist_mbid) {
        this.artist_mbid = artist_mbid;
    }

    public Long getTotal_listen_count() {
        return total_listen_count;
    }

    public void setTotal_listen_count(Long total_listen_count) {
        this.total_listen_count = total_listen_count;
    }

    @Override
    public String toString() {
        return "PopularityEntity{" +
                "artist_mbid='" + artist_mbid + '\'' +
                ", total_listen_count=" + total_listen_count +
                '}';
    }

    @Override
    public int compareTo(PopularityEntity o) {


        //Come back to this to understand compareTo

        if(this.total_listen_count == null && o.total_listen_count == null){
            return 0;
        } else if(this.total_listen_count != null && o.total_listen_count == null){
            return 1;
        } else if(this.total_listen_count == null && o.total_listen_count != null){
            return -1;
        }

        return this.total_listen_count.compareTo(o.total_listen_count);

    }
}
