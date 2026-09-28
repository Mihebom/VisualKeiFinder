package com.example.demo.service;

import com.example.demo.entity.lastfmentities.*;
import com.example.demo.entity.musicbrainzentities.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncConfigurer;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

//Handles the processing of data related to artists

@Service
public class ArtistService {

    @Value("${api.key}")
    private String apiKey;

    @Value("${lastfm.url}")
    private String lastfmUrl;

    @Value("${musicbrainz.url}")
    private String musicbrainzUrl;

    @Value("${musicbrainzreleasegroup.url}")
    private String musicbrainzReleaseUrl;

    @Value("${musicbrainzrecording.url}")
    private String musicbrainzRecordingUrl;

    @Value("${musicbrainzartist.url}")
    private String musicbrainzArtistUrl;

    private RestClient restClient = RestClient.create();

    //Migrate service related methods from artist controller here
    // Make sure only necessary methods are async

    //For now
    private int releaseCount;

    private int singleCount;

    private int itemsPerPage = 12;

    //MusicBrainz suggests 1 rate per limit for free users to ensure optimal performance of application
    private long rateLimit = 1000;

    //To hold random cover for artist
    private String artistCover = "";

    @Autowired
    CoverService coverService;

    //Parallel
    // Retrieves the first 10 initial releases of an artist
    // Parameters:
    //   id - the MusicBrainzID of the artist to retrieve data of
    //   type - the type of release, album or single
    //   artist - the artist of releases
    @Async
    public CompletableFuture<ReleaseGroupEntity[]> getReleases(String id, String type, String artist) throws InterruptedException {

        int pageNums = 0;

        ReleaseDataWrapper response;

        UriComponents query = null;

        ReleaseGroupEntity[] data = {};


        //sub array that will hold each set of 10 items for releases
        ReleaseGroupEntity[] initialReleases = {};


        // we set the limit to 50 as an artist may not have more than 50 releases
        query = UriComponentsBuilder.fromUriString(musicbrainzReleaseUrl)
                .queryParam("query", "arid:" + id + " AND primarytype:" + type)
                .queryParam("fmt", "json")
                .queryParam("limit",    50)
                .queryParam("offset", 0)
                .build();

        System.out.println(query);

        response = restClient.get().uri(query.toUri())
                .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                .retrieve()
                .body(ReleaseDataWrapper.class);

        data = response.getReleaseGroups();

        //sorts the releases from newest to oldest
        Arrays.sort(data);

//        System.out.println(query.toUriString());

        //defines the number of pages to generate based on the total amount of releases / itemsPerPage
        pageNums = (int) Math.ceil((double) response.getCount() /itemsPerPage);

        System.out.println(query);

        //if there is more than 1 page of content, create a subarray showing the first 10 releases. Otherwise, return the sorted array as is
        if(pageNums > 1) {

            initialReleases = Arrays.copyOfRange(data, 0, 10);

            // singleCount and releaseCount are used to define whether there are more releases to show past the
            // initial releases showcased
            // come back later
            if(type.equals("single")){
                singleCount = data.length;

            } else {
                releaseCount = data.length;
            }

        } else {
            initialReleases = data;
            // singleCount and releaseCount are used to define whether there are more releases to show past the
            // initial releases showcased
            if(type.equals("single")){
                singleCount = data.length;

            } else {
                releaseCount = data.length;
            }
        }

        //Iterates through each release item in array in parallel and fetches and sets individual cover url
        //Research parallel next week
        //Parallel runs everything at the same time so it only takes as long as the longest response time to retrieve a subArr comapared to having to wait each api call to finish before we move onto the next one

        Arrays.stream(initialReleases).parallel().forEach(r -> {


            try {
                r.setCoverUrl(coverService.getCover(r.getTitle(), artist,2).get());
            } catch (InterruptedException | ExecutionException e) {
                throw new RuntimeException(e);
            }


        });

//        System.out.println(Thread.currentThread().getName() + " in getReleases()");

        return CompletableFuture.completedFuture(initialReleases);
    }


    @Async
    public CompletableFuture<TrackInfoEntity[]> getTopTracks(String artist) throws InterruptedException {



        TrackInfoEntity[] topTracks = {};

        try {

            UriComponents query = UriComponentsBuilder.fromUriString(lastfmUrl)
                    .queryParam("method", "artist.gettoptracks")
                    .queryParam("artist",artist)
                    .queryParam("api_key", apiKey)
                    .queryParam("format", "json")
                    .queryParam("limit",10)
                    .build();


            topTracks = restClient.get().uri(query.toUri())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(LastFMWrapper.class).getTopTrack().getTopTracks();

            Arrays.stream(topTracks).parallel().forEach(t -> {



                try {

                    AlbumInfoEntity album = findAlbum(artist,t.getName()).get();

                    if(album != null){
                        t.setAlbum(album);
                        System.out.println(t.getAlbum().getTitle());
                    } else {
                        t.setReleaseTitle(t.getName());
                    }

                    //if the album is not null, use its cover for the top track carousel.
                    // if it is null, find the cover for the single instead
                    if(t.getAlbum() != null) {

                        t.setCover(t.getAlbum().getImage()[3].getUrl());
                    } else {
                        t.setCover(coverService.getCover(t.getName().toLowerCase(), artist,4).get());
                    }


                } catch (InterruptedException | ExecutionException e) {
                    System.out.println("From {" + this.getClass().getName() + "}.getTopTracks :" + e.getMessage());
                    throw new RuntimeException(e);
                }

            });

        }catch (Exception e){

            System.out.println("testMethod in class:" + this.getClass().getName());

        }

        System.out.println(Thread.currentThread().getName() + " in testMethod()");

        return CompletableFuture.completedFuture(topTracks);
    }

    //Find that album that a track belongs to
    public CompletableFuture<AlbumInfoEntity> findAlbum(String artist, String track){

        AlbumInfoEntity albumInfo = null;


        try{

            UriComponents query = UriComponentsBuilder.fromUriString(lastfmUrl)
                    .queryParam("method","track.getInfo")
                    .queryParam("api_key",apiKey)
                    .queryParam("artist",artist)
                    .queryParam("track",track)
                    .queryParam("format","json")
                    .build();

            System.out.println(query.toUriString());

            albumInfo = restClient.get()
                    .uri(query.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(LastFMWrapper.class)
                    .getTrackInfo()
                    .getAlbum();

        } catch (Exception e){

            System.out.println("findAlbum in class:" + this.getClass().getName() + " error:" + e.getMessage());

        }

          return CompletableFuture.completedFuture(albumInfo);

    }


    // Getting the release-group ID (album) for all top tracks so that when clicked it takes the user to
    // the album page that the track belongs
    // Parameters:
    //   track - one of the top tracks
    //   artist - the creator of the track
    @Async
    public void setReleaseID(TrackInfoEntity track, String artist) throws InterruptedException {

        ReleaseGroupEntity release = null;

        try {

            // recording refers to the track
            UriComponents query = UriComponentsBuilder.fromUriString(musicbrainzRecordingUrl).queryParam("query", "recording:" + track.getName() + " AND artist:" + artist + " AND primarytype:album")
                    .queryParam("fmt", "json")
                    .build();

//            System.out.println(query.toUriString());

            //MusicBrainzs rate limit is 1 request per second
            Thread.sleep(rateLimit);

            // extracts the release group the track belongs to
            release = restClient.get().uri(query.toUri())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(ReleaseDataWrapper.class).getRecordings()[0].getReleases()[0].getReleaseGroup();

            // we set the releaseGroupID and releaseTitle to the track
            // so that this data can be used for queries
            track.setReleaseGroupID(release.getId());
            track.setReleaseTitle(release.getTitle());

        }catch (Exception e){
            System.out.println("Release ID ("+track.getName()+") in setReleaseID(): " + e.getMessage() + " in:" + this.getClass().getName());

        }

//        System.out.println(Thread.currentThread().getName() + " in setReleaseID()");


    }



    // retrieves the artists' current activity e.g. still active or disbanded and their lifespan, this information is added to the model
    // Parameters:
    //   id - the MusicBrainzID of the artist to retrieve activity data for
    //   model - the model to add the data to
    public void getStatus(String id, Model model) throws InterruptedException {

        String start = "";
        String end = "";
        Boolean status = null;

        UriComponents query = UriComponentsBuilder.fromUriString(musicbrainzUrl).queryParam("query", "arid:" + id)
                .queryParam("fmt","json").build();

        try {

            //MusicBrainzs rate limit is 1 request per second
            Thread.sleep(rateLimit);

            ArtistEntity artist = restClient.get().uri(query.toUri())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(ArtistSearchWrapper.class).getArtists()[0];

            // we create a substring of both the start and begin date to extract only the year
            start = artist.getLifeSpan().getBegin().substring(0,4);
            end = artist.getLifeSpan().getEnd().substring(0,4);
            status = artist.getLifeSpan().getEnded();
        } catch (Exception e){
            System.out.println(e.getMessage());
        }




        model.addAttribute("start",start);
        model.addAttribute("end",end);
        model.addAttribute("ended",status);

//        System.out.println(Thread.currentThread().getName() + " in getStatus()");


    }




    // Retrieves a list of all the streaming service URLs for an artist and assigns it to the model
    // Parameters:
    //   id - the MusicBrainzId of the artist
    //   model - the model that the URLs are added to
    @Async
    public CompletableFuture<List<URLEntity>> getUrls(String id) throws InterruptedException {

        RelationEntity[] relations = {};

        List<URLEntity> streamingUrls = new ArrayList<>();

        try{

            UriComponents query = UriComponentsBuilder.fromUriString(musicbrainzArtistUrl + id)
                    .queryParam("inc", "url-rels")
                    .queryParam("fmt","json")
                    .build();

//            System.out.println(query.toUriString());

            //MusicBrainzs rate limit is 1 request per second
            Thread.sleep(rateLimit);

            // Here we are receiving all the urls related to the artist in the MusicBrainz Database
            relations = restClient.get().uri(query.toUri())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(ArtistSearchWrapper.class).getRelations();


            // Go through all the urls and retrieve the specified streaming urls
            streamingUrls = findStreamingService(relations,"Youtube","Amazon","Spotify","Apple","Deezer","Soundcloud","Tidal").get();




        } catch (Exception e){
            System.out.println("Error in " + this.getClass().getName() + " for getUrls(): " + e.getMessage());
            e.printStackTrace();
        }


//        System.out.println(Thread.currentThread().getName() + " in getUrls()");

        return CompletableFuture.completedFuture(streamingUrls);
    }


    // Finds the specified streaming URLs
    // Returns a list of streaming URLs
    // Parameters:
    //   relations - an array consisting of all the URLs related to the artist
    //   streamingService - an array of all the streaming services to search for
    @Async
    public CompletableFuture<List<URLEntity>> findStreamingService(RelationEntity[] relations, String... streamingService) throws InterruptedException {

        List<URLEntity> streamingUrls = new ArrayList<>();

        // For each streaming service, find the appropriate url in the relations array
        for (String service : streamingService) {

            for (RelationEntity r : relations) {

                String url = r.getUrl().getResource();

                if (!url.isEmpty() && url.contains(service.toLowerCase()) && !url.contains("jp")) {


                    URLEntity streamingUrl = r.getUrl();

                    // Source credit is used when an artist has a different streaming page for separate works
                    if (!r.getSourceCredit().isEmpty())
                        streamingUrl.setName(service + " (" + r.getSourceCredit() + ")");
                    else
                        streamingUrl.setName(service);

                    streamingUrls.add(streamingUrl);

//                    System.out.println(streamingUrl.getName());

                }

            }
        }

        //Sorts the list and then removes any duplicate entries i.e multiple of the same streaming service but from different countries
        streamingUrls = streamingUrls.stream().sorted().distinct().toList();

//        System.out.println(Thread.currentThread().getName() + " in getStreamingService()");

        return CompletableFuture.completedFuture(streamingUrls);

    }

    // Uses user input to search for a given artist
    // Returns generated HTML file as a response
    // Parameters:
    //   search - contains the user input for search, used if the MBID does no match the one in the LastFM database
    //   id - the MusicBrainz ID (MBID) for artist used for precise search
    //   model - the model that contains the response for the search of similar artists
    @Async
    public CompletableFuture<ArtistLastFMEntity[]> searchSimilarArtists(String search) throws InterruptedException {

        ArtistLastFMEntity[] similarArtists = {};



        try {

            UriComponents uri = null;

            // Retrieve the first item in the artist list (as it will be the searched artist) and make a call to lastFm using the artists' name
            // To find the top 10 most similar artists
            uri = UriComponentsBuilder.fromUriString(lastfmUrl).queryParam("method", "artist.getSimilar")
                    .queryParam("artist", search)
                    .queryParam("api_key", apiKey)
                    .queryParam("limit", 10)
                    .queryParam("format", "json")
                    .build();
            System.out.println(uri);

            LastFMWrapper response = restClient.get()
                    .uri(uri.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(LastFMWrapper.class);


            similarArtists = response.getSimilar().getArtists();


            //get similar artists cover - come back to this find something faster
            Arrays.stream(similarArtists).forEach(a -> {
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

    public int getSingleCount() {
        return singleCount;
    }

    public int getReleaseCount() {
        return releaseCount;
    }

    public void clearSingleAndReleaseCount() {
        singleCount = 0;
        releaseCount = 0;
    }

}
