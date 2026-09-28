package com.example.demo.rest;

import com.example.demo.entity.lastfmentities.*;
import com.example.demo.entity.musicbrainzentities.*;
import com.example.demo.service.CoverService;
import com.example.demo.service.SearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;
import org.thymeleaf.standard.expression.Fragment;
import tools.jackson.databind.ObjectMapper;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

// Handles all requests to search related queries in this application
@Controller
@RequestMapping("/v1/search")
public class SearchController {

    @Value("${api.key}")
    private String apiKey;

    @Value("${lastfm.url}")
    private String lastfmUrl;

    @Value("${musicbrainz.url}")
    private String musicbrainzUrl;

    @Value("${deezer.url}")
    private String deezerUrl;

    @Value("${deezeralbum.url}")
    private String deezerAlbumUrl;

    @Value("${musicbrainzreleasegroup.url}")
    private String musicbrainzReleaseUrl;

    private int itemsPerPage = 12;

    private final RestTemplate restTemplate = new RestTemplate();

    @Autowired
    private SearchService searchService;

    @Autowired
    private CoverService coverService;


    @GetMapping("/search_result")
    public String search_result(){



        return "search_result";
    }

    @GetMapping("/result")
    public String genre_result() throws ExecutionException, InterruptedException {



        return "genre_result";
    }


    // Returns an HTML fragment ( of the webpage ) that contains the top visual kei artists within a given genre
    // Parameters:
    //   genre - the specific genre to search for the top visual kei artists in
    //   model - holds a list of the top visual kei artists within the genre
    @GetMapping("/fragments/fr_view1")
    public String view1Fragment(@RequestParam(required = false, name = "genre") String genre, Model model) throws ExecutionException, InterruptedException {


        CompletableFuture<List<ArtistEntity>> topArtists = searchService.getTopArtistsByGenre(model, genre);

        model.addAttribute("topArtists",topArtists.get());

        return "fragments/genre_result_fragments :: fr_view1";
    }

    // Returns an HTML fragment ( of the webpage ) that contains the artists within a given genre
    // Parameters:
    //   genre - the genre to search for visual kei artists in
    //   page - represents an indicator for the next set of artists to show
    //   model - to hold the data to be used in rendering HTML response
    @GetMapping("/fragments/fr_view2")
    public String view2Fragment(@RequestParam(required = false, name = "genre") String genre, @RequestParam("page") int page, Model model) throws ExecutionException, InterruptedException {

        List<ArtistEntity> artists = searchService.getArtistsByGenre(genre,page,model).get();

        artists.parallelStream().forEach(a -> {
            try {
                a.setImage(coverService.getCover(a).get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        });

        model.addAttribute("artists", artists);

        return "fragments/genre_result_fragments :: fr_view2";

    }

    // Returns an HTML fragment ( of the webpage ) that contains the result of a search query for a given artist
    // Parameters:
    // search - contains the artist name used in search query
    // model - holds the list of artists that matched the search term
    @GetMapping("/fragments/fr_view3")
    public String view3Fragments(@RequestParam(required = true, name = "search") String search, Model model) throws ExecutionException, InterruptedException {

        ArtistLastFMEntity[] similar = {};

        ArtistEntity[] artists = searchService.searchArtist(search).get();

        //If the search query lead to no result, do not make a query for similar artists as this is redundant
        if(artists.length != 0) {
            similar = searchService.searchSimilarArtists(search).get();
        }

        model.addAttribute("artists", artists);
        model.addAttribute("similar", similar);

        return "fragments/search_page_fragments :: fr_view3";
    }


//    // Returns an HTML fragment ( of the webpage ) that contains the similar artists of the artist in the search query
//    // Parameters:
//    // search - the name of the artist used in the search query
//    // model - holds a list of similar artists
//    @GetMapping("/fragments/fr_view4")
//    public String view4Fragments(@RequestParam(required = true, name = "search") String search, Model model) throws ExecutionException, InterruptedException {
//
//
//        ArtistLastFMEntity[] similar = searchService.searchSimilarArtists(search).get();
//
//
//        // if the similar artists array is empty (no artist can be found) show the appropriate error message to the client
//        if (similar.length == 0) {
//            return "fragments/search_page_fragments :: fr_view6";
//        }
//
//        model.addAttribute("similar", similar);
//
//        return "fragments/search_page_fragments :: fr_view4";
//    }


}
