package com.example.demo.service;

import com.example.demo.entity.lastfmentities.ArtistLastFMEntity;
import com.example.demo.entity.lastfmentities.LastFMWrapper;
import com.example.demo.entity.musicbrainzentities.ArtistEntity;
import com.example.demo.entity.musicbrainzentities.ArtistMBIDS;
import com.example.demo.entity.musicbrainzentities.ArtistSearchWrapper;
import com.example.demo.entity.musicbrainzentities.PopularityEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;
import tools.jackson.databind.ObjectMapper;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Service
public class SearchService {

    private final CoverService coverService;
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

    private RestClient restClient = RestClient.create();

    private int itemsPerPage = 12;

    public SearchService(CoverService coverService) {
        this.coverService = coverService;
    }

    private long rateLimit = 1000;

    //Finds the top 10 artists within a given genre and adds the list to a model
    // Parameters:
    //   model - the model the list is added to
    //   genre - string representation of genre used for search request
    @Async
    public CompletableFuture<List<ArtistEntity>> getTopArtistsByGenre(Model model, String genre) throws InterruptedException {

        List<ArtistEntity> artists = new ArrayList<>();

        //Contains artists' unique MusicBrainz IDs (MBIDS)
        ArtistMBIDS artistMBIDS = new ArtistMBIDS();

        PopularityEntity[] result = {};

        List<ArtistEntity> topArtists = new ArrayList<>();

        UriComponents query = null;

        try{

            if(genre == null) {
                query = UriComponentsBuilder.fromUriString(musicbrainzUrl)
                        .queryParam("query", "tag:(visual+kei)")
                        .queryParam("limit",10)
                        .queryParam("fmt","json")
                        .build();

            } else {
                query = UriComponentsBuilder.fromUriString(musicbrainzUrl)
                        .queryParam("query", "tag:(visual+kei) AND tag:(" + genre + ")")
                        .queryParam("limit",10)
                        .queryParam("fmt","json")
                        .build();
            }


            //MusicBrainzs rate limit is 1 request per second
            Thread.sleep(rateLimit);

            // Iterate through each artist in response and add their MBIDs to a list
            // The MBIDs are extracted from each artist and placed into a list
            // as the API calls for only their MBIDs to be sent in the body of a post request
            // and, it prevents the need to make an API call to the endpoint for each MBID
            // since the API allows multiple MBIDs to be sent at once
            artists = Arrays.stream(restClient.get().uri(query.toUri())
                    .headers(h -> h.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(ArtistSearchWrapper.class).getArtists()).toList();

            artists.parallelStream().forEach(artist -> {

                try {

                    artist.setImage(coverService.getCover(artist).get());

                } catch (InterruptedException | ExecutionException e) {
                    throw new RuntimeException(e);
                }

            });

//            artists.forEach(a -> artistMBIDS.getArtist_mbids().add(a.getId()));
//
//            try{
//
//                HttpHeaders headers = new HttpHeaders();
//
//                headers.setContentType(MediaType.APPLICATION_JSON);
//
//                headers.setBearerAuth("e1bf5e31-992b-46bc-96a4-f14c8c64c0af");
//
//                query = UriComponentsBuilder.fromUriString("https://api.listenbrainz.org/1/popularity/artist").build();
//
//                //MusicBrainzs rate limit is 1 request per second
//                Thread.sleep(rateLimit);
//
//                result  = restClient.post().uri(query.toUri())
//                        .headers(h -> {
//                                    h.add("User-Agent", "Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )");
//                                    h.addAll(headers);
//                                })
//                        .body(artistMBIDS)
//                        .retrieve()
//                        .body(PopularityEntity[].class);
//
//
//                // The ListenBrainz API returns the artists MBID and their corresponding popularity value as a response
//                // We sort by the popularity value in reverse order so that the artists order in the list is
//                // most - least popular
//                Arrays.sort(result, Comparator.nullsLast(Collections.reverseOrder()));
//
//
//
//                //If the genre returns more than or equal to 10 artists, return the first 10 items from the sorted array
//                if(result.length >= 10){
//
//                    result = Arrays.copyOfRange(result, 0,10);
//                }
//
//                // Matches each artist in the popularity array to the appropriate artist in the artists list
//                // when a match occurs add the artist within the artists list to the topArtists list
//                for (PopularityEntity p : result) {
//
//                    artists.parallelStream()
//                            .filter(a -> a.getId().equals(p.getArtist_mbid()))
//                            .forEach(topArtists::add);
//
//                }
//
//
//
//            } catch (Exception e) {
//                e.printStackTrace();
//            }

        } catch (Exception e){

            System.out.println(e.getMessage() + "from:" + this.getClass().getName() + " for get");

        }

        Thread.sleep(rateLimit);


        return CompletableFuture.completedFuture(artists);

    }


    // Uses user input to search for a given artist
    // Returns generated HTML file as a response
    // Parameters:
    //   search - containers the user input for search
    //   model - the model that contains both the response for the artist search query and the search of similar artists
    @Async
    public CompletableFuture<ArtistEntity[]> searchArtist(String search) throws InterruptedException {


        ArtistEntity[] artists = {};


        try {

            UriComponents uri = UriComponentsBuilder.fromUriString(musicbrainzUrl)
                    // This is for cases where the main artist name stored in the MusicBrainz database
                    // is in kanji or hiragana. Sort-name allows for those same artists to be searched for in English as MusicBrainz presents all sort-names in English.
                    // The OR condition allows for each search option to be exhausted in finding the correct artist
                    .queryParam("query", "artist:" + search + " OR " + "sortname:" + search + " AND tag:(visual + kei)")
                    .queryParam("fmt", "json")
                    .build();

            System.out.println(uri.toUriString());

            //MusicBrainzs rate limit is 1 request per second
            Thread.sleep(rateLimit);

            artists = restClient.get()
                    .uri(uri.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(ArtistSearchWrapper.class)
                    .getArtists();




        //get artist cover
        Arrays.stream(artists).forEach(a -> {
            try {
                a.setImage(coverService.getCover(a).get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        });


        } catch (Exception e) {
            e.printStackTrace();
        }



        return CompletableFuture.completedFuture(artists);

    }

    // Retrieves artists similar to the given user input
    // Returns generated HTML file as a response
    // Parameters:
    //   search - containers the user input for search
    //   model - the model that contains both the response for the artist search query and the search of similar artists
    @Async
    public CompletableFuture<ArtistLastFMEntity[]> searchSimilarArtists(String search){

        ArtistLastFMEntity[] similarArtists = {};



        try {

            UriComponents uri = null;


            // Retrieve the first item in the artist list (as it will be the searched artist) and make a call to lastFm using the artists' MBID
            // To find the top 10 most similar artists
            uri = UriComponentsBuilder.fromUriString(lastfmUrl).queryParam("method", "artist.getSimilar")
                    .queryParam("artist", search)
                    .queryParam("api_key", apiKey)
                    .queryParam("limit", 9)
                    .queryParam("format", "json")
                    .build();


            System.out.println(uri.toUriString());
            LastFMWrapper response = restClient.get()
                    .uri(uri.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(LastFMWrapper.class);


            similarArtists = response.getSimilar().getArtists();



            //get similar artists cover - come back to this find something faster
            Arrays.stream(similarArtists).parallel().forEach(a -> {
                try {
                    a.setCoverImg(coverService.getCover(a).get());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }



        return CompletableFuture.completedFuture(similarArtists);

    }

    // retrieves artists within a given genre
    // Adds data to the model
    // Parameters:
    //   genre - a string representation of a given genre
    //   page - the current page
    //   model - to hold the data to be used in rendering HTML response
    @Async
    public CompletableFuture<List<ArtistEntity>> getArtistsByGenre(String genre, int page, Model model) throws InterruptedException {
        List<ArtistEntity> artists = new ArrayList<>();

        UriComponents uri = null;



            uri = UriComponentsBuilder.fromUriString(musicbrainzUrl)
                    .queryParam("query", "tag:(visual AND kei) AND tag:" + genre)
                    .queryParam("offset",(page - 1)*itemsPerPage)
                    .queryParam("limit", itemsPerPage)
                    .queryParam("fmt", "json")
                    .build();

        int pageNums = 0;

        //MusicBrainzs rate limit is 1 request per second
        Thread.sleep(rateLimit);

        ArtistSearchWrapper result = restClient.get()
                .uri(uri.toString())
                .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                .retrieve()
                .body(ArtistSearchWrapper.class);

        artists = Arrays.asList(result.getArtists());



        //debug - count of total results
        System.out.println("TOTAL RESULTS:" + result.getCount());

        //Calc for page numbers based on number of items in list and limit of items to be shown per page
        pageNums = (int) Math.ceil(((double) result.getCount() /itemsPerPage));

        System.out.println(pageNums);

        model.addAttribute("pageNums", pageNums);

        return CompletableFuture.completedFuture(artists);

    }

}
