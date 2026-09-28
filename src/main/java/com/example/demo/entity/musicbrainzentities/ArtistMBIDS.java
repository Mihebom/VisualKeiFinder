package com.example.demo.entity.musicbrainzentities;


import java.util.ArrayList;

// This class represents a list of artist MBIDs
// For Java Object to JSON conversion to send data within a request
public class ArtistMBIDS {

    private ArrayList<String> artist_mbids =  new ArrayList<>();

    public ArrayList<String> getArtist_mbids() {
        return artist_mbids;
    }

    public void setArtist_mbids(ArrayList<String> artist_mbids) {
        this.artist_mbids = artist_mbids;
    }
}
