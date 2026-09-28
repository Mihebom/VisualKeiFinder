package com.example.demo.entity.lastfmentities;

import com.example.demo.entity.toDelete.ResultsEntity;
import com.fasterxml.jackson.annotation.JsonProperty;

// Wrapper for entities related to artist information
public class LastFMWrapper {

    @JsonProperty("album")
    private AlbumInfoEntity albumInfoEntity;

    @JsonProperty("similarartists")
    private SimilarArtistEntity similar;

    @JsonProperty("tracks")
    private TrackEntity tracks;

    @JsonProperty("toptracks")
    private TopTrackEntity topTrack;

    @JsonProperty("topartists")
    private TopArtistEntity topArtists;

    @JsonProperty("results")
    private ResultEntity results;

    @JsonProperty("topalbums")
    private TopAlbumEntity topAlbum;

    @JsonProperty("track")
    private TrackInfoEntity trackInfo;



    public AlbumInfoEntity getAlbumInfoEntity() {
        return albumInfoEntity;
    }

    public void setAlbumInfoEntity(AlbumInfoEntity albumInfoEntity) {
        this.albumInfoEntity = albumInfoEntity;
    }

    public SimilarArtistEntity getSimilar() {
        return similar;
    }

    public void setSimilar(SimilarArtistEntity similar) {
        this.similar = similar;
    }

    public TrackEntity getTracks() {
        return tracks;
    }

    public void setTracks(TrackEntity tracks) {
        this.tracks = tracks;
    }

    public TopTrackEntity getTopTrack() {
        return topTrack;
    }

    public void setTopTrack(TopTrackEntity topTrack) {
        this.topTrack = topTrack;
    }

    public TopArtistEntity getTopArtists() {
        return topArtists;
    }

    public void setTopArtists(TopArtistEntity topArtists) {
        this.topArtists = topArtists;
    }

    public ResultEntity getResults() {
        return results;
    }

    public void setResults(ResultEntity results) {
        this.results = results;
    }

    public TopAlbumEntity getTopAlbum() {
        return topAlbum;
    }

    public void setTopAlbum(TopAlbumEntity topAlbum) {
        this.topAlbum = topAlbum;
    }

    public TrackInfoEntity getTrackInfo() {
        return trackInfo;
    }

    public void setTrackInfo(TrackInfoEntity trackInfo) {
        this.trackInfo = trackInfo;
    }
}
