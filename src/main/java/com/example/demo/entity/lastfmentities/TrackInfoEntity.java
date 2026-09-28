package com.example.demo.entity.lastfmentities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

// This class represents any information related to a track e.g. the artist
@JsonIgnoreProperties(ignoreUnknown = true)
public class TrackInfoEntity {

    @JsonProperty("name")
    private String name;

    @JsonProperty("artist")
    private ArtistLastFMEntity artist;

    //
    @JsonProperty("image")
    private ImageEntity[] covers;

    @JsonProperty("album")
    private AlbumInfoEntity album;

    // Used for top track cover
    private String cover;

    //ID of release group this track belongs to
    private String releaseGroupID;

    //Name of release track belongs to
    private String releaseTitle;



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArtistLastFMEntity getArtist() {
        return artist;
    }

    public void setArtist(ArtistLastFMEntity artist) {
        this.artist = artist;
    }



    public String getReleaseGroupID() {
        return releaseGroupID;
    }

    public void setReleaseGroupID(String releaseGroupID) {
        this.releaseGroupID = releaseGroupID;
    }

    public String getReleaseTitle() {
        return releaseTitle;
    }

    public void setReleaseTitle(String releaseTitle) {
        this.releaseTitle = releaseTitle;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public ImageEntity[] getCovers() {
        return covers;
    }

    public void setCovers(ImageEntity[] covers) {
        this.covers = covers;
    }

    public AlbumInfoEntity getAlbum() {
        return album;
    }

    public void setAlbum(AlbumInfoEntity album) {
        this.album = album;
    }
}
