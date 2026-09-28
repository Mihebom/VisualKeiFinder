package com.example.demo.entity.musicbrainzentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
// Wrapper for the entities related to artist information
@JsonIgnoreProperties(ignoreUnknown = true)
public class ArtistSearchWrapper {



//    @JsonProperty("results")
//    ResultsEntity resultsEntity;
//
//    ArtistSearchEntity(ResultsEntity resultsEntity){
//        this.resultsEntity = resultsEntity;
//    }
//    public ResultsEntity getResultsEntity() {
//        return resultsEntity;
//    }
//    public void setResultsEntity(ResultsEntity resultsEntity) {
//        this.resultsEntity = resultsEntity;
//    }
    @JsonProperty("count")
    Integer count;

    @JsonProperty("offset")
    Integer offset;

    @JsonProperty("artists")
    ArtistEntity[] artists;

//    @JsonProperty("urls")
//    ArtistURLEntity[] urls;

    @JsonProperty("urls")
    URLEntity[] urls;

    @JsonProperty("relations")
    RelationEntity[] relations;


    public ArtistSearchWrapper(Integer count, Integer offset, ArtistEntity[] artists, URLEntity[] urls, RelationEntity[] relations) {
        this.count = count;
        this.offset = offset;
        this.artists = artists;
        this.urls = urls;
        this.relations = relations;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public Integer getOffset() {
        return offset;
    }

    public void setOffset(Integer offset) {
        this.offset = offset;
    }

    public ArtistEntity[] getArtists() {
        return artists;
    }

    public void setArtists(ArtistEntity[] artists) {
        this.artists = artists;
    }

    public URLEntity[] getUrls() {
        return urls;
    }

    public void setUrls(URLEntity[] urls) {
        this.urls = urls;
    }

    public RelationEntity[] getRelations() {
        return relations;
    }

    public void setRelations(RelationEntity[] relations) {
        this.relations = relations;
    }
}
