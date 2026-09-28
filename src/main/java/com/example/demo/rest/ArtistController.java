package com.example.demo.rest;

import com.example.demo.entity.lastfmentities.ImageEntity;
import com.example.demo.entity.lastfmentities.LastFMWrapper;
import com.example.demo.entity.lastfmentities.TrackInfoEntity;
import com.example.demo.entity.musicbrainzentities.*;
import com.example.demo.service.ArtistService;
import com.example.demo.service.CoverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

// Manages all requests made to the artist resource
@Controller
@RequestMapping("/v1/artist")
public class ArtistController {

    @Autowired
    private ArtistService artistService;

    private int itemsPerPage = 12;

    private final RestTemplate restTemplate = new RestTemplate();
    @Autowired
    private CoverService coverService;


    // Handles a get request to retrieve information related to an artist such as their discography etc.
    // Returns an HTML file rendered with this information
    // Parameters:
    //   id - refers to the MusicBrainzID of the artist
    //   artist - the artist
    //   model - the model to add the data to
    @GetMapping("/artist_page")
    public String artist_page(@RequestParam(required = true, name = "id") String id, @RequestParam(name = "artist") String artist, Model model) throws ExecutionException, InterruptedException {


        model.addAttribute("img", coverService.getCover(artist).get());
        model.addAttribute("artistname", artist);

        return "artist_page";
    }


    // Returns an HTML fragment ( of the webpage ) that contains the top tracks of an artist
    // Parameters:
    // artist - holds the artist name sent in get request
    // model - stores a list of the artist top tracks
    @GetMapping("/fragments/fr_view1")
    public String view1Fragment(@RequestParam(name = "artist") String artist, Model model) throws ExecutionException, InterruptedException {

        CompletableFuture<TrackInfoEntity[]> topTracks = artistService.getTopTracks(artist);
        model.addAttribute("topTracks", topTracks.get());


        return "fragments/artist_page_fragments :: fr_view1";


    }

    // Returns an HTML fragment ( of the webpage ) that contains an artist releases, both single and albums
    // Parameters:
    // artist - the name of the artist sent in the GET request
    // model - holds the artists releases
    @GetMapping("/fragments/fr_view2")
    public String view2Fragment(@RequestParam(name = "artist") String artist,@RequestParam(required = true, name = "id") String id, Model model) throws ExecutionException, InterruptedException {

        String imgUrl;

        // two subArrays that holds both the album and single of an artist
        ReleaseGroupEntity[] rSubArr = artistService.getReleases(id, "album",artist).get();


        ReleaseGroupEntity[] sSubArr = artistService.getReleases(id, "single",artist).get();


        model.addAttribute("releases", rSubArr);
        model.addAttribute("singles", sSubArr);
        model.addAttribute("rSize", artistService.getReleaseCount());
        model.addAttribute("sSize", artistService.getSingleCount());
        model.addAttribute("artistname", artist);

        return "fragments/artist_page_fragments :: fr_view2";
    }

    // Returns an HTML fragment ( of the webpage ) that contains the streaming URLs for a given artist
    // Parameters:
    // id - contains the MusicBrainz ID (MBID) of an artist, sent within the GET request
    // model - stores a list of the artists streaming URLs
    @GetMapping("/fragments/fr_view3")
    public String view3Fragment(@RequestParam(required = true, name = "id") String id, Model model) throws ExecutionException, InterruptedException {

        model.addAttribute("urls", artistService.getUrls(id).get());

        return "fragments/artist_page_fragments :: fr_view3";
    }

    // Returns an HTML fragment ( of the webpage ) that contains a list of artists similar to a given artist
    // Parameters:
    // artist - the artist name used to search for similar artists
    // model - holds the list of similar artists
    @GetMapping("/fragments/fr_view4")
    public String view4Fragment(@RequestParam(required = true, name = "id") String id, @RequestParam(required = true, name ="artist") String artist, Model model) throws ExecutionException, InterruptedException {


        model.addAttribute("similar", artistService.searchSimilarArtists(artist).get());

        return "fragments/artist_page_fragments :: fr_view4";

    }

    // Returns an HTML fragment ( of the webpage ) that contains the current status of an artist e.g. if they have disbanded etc.
    // Parameters:
    // id - contains the MusicBrainz ID (MBID) of an artist, sent within the GET request
    // model - holds the status information for a given artist
    @GetMapping("/fragments/fr_view5")
    public String view5Fragment(@RequestParam(required = true, name = "id") String id, Model model) throws ExecutionException, InterruptedException {
        artistService.getStatus(id, model);

        return "fragments/artist_page_fragments :: fr_view5";
    }


}
