package com.example.demo.service;

import com.example.demo.entity.deezerentities.AudioDataEntity;
import com.example.demo.entity.deezerentities.DeezerWrapper;
import com.example.demo.entity.deezerentities.TrackISRCEntity;
import com.example.demo.entity.musicbrainzentities.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import javax.print.attribute.standard.Media;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

// This service class performs external requests based on given queries, processes the response, and returns the data to
// the client
@Service
public class ReleaseService {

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

    @Value("${deezertrack.url}")
    private String deezerTrackUrl;

    @Value("${musicbrainzreleasegroup.url}")
    private String musicbrainzReleaseGroupUrl;

    @Value("${musicbrainzrelease.url}")
    private String musicbrainzReleaseUrl;

    @Value("${musicbrainzurl.url}")
    private String musicbrainzurlUrl;

    @Autowired
    CoverService coverService;

    private final RestClient restClient = RestClient.create();

    private int itemsPerPage = 12;

    private static int pageNums;

    private long rateLimit = 1000;


    // Retrieves all the releases for a given artist
    // Returns an array of releases
    // Parameters:
    //   id - represents the MBID of the artist for the search query
    //   type - represents the type of release to search for i.e. Album or Single
    //   page - represents the current paging of an artists' release
    @Async
    public CompletableFuture<ReleaseGroupEntity[]> getReleases(String id, String artist, String type, int page, Model model) throws InterruptedException {


        // To paginate the results, an offset is used to show a different set of releases based on the page number
        int offset = (page-1)*itemsPerPage;

        ReleaseDataWrapper response = null;

        UriComponents uri = UriComponentsBuilder.fromUriString(musicbrainzReleaseGroupUrl)
                .queryParam("query", "arid:" + id + " AND primarytype:" + type)
                .queryParam("fmt", "json")
                .queryParam("limit", itemsPerPage)
                .queryParam("offset", offset)
                .build();

        //MusicBrainzs rate limit is 1 request per second
        Thread.sleep(rateLimit);

        response = restClient.get()
                .uri(uri.toString())
                .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                .retrieve().body(ReleaseDataWrapper.class);

        ReleaseGroupEntity[] result = response.getReleaseGroups();

        //Calculates the amount of pages to generate based on (totalAmountOfItems/itemsPerPage)
        // Rounds up to account for remaining elements i.e. when the item count on a particular page is less than itemsPerPage
        // tomorrow
        pageNums = (int) Math.ceil((double) response.getCount() /itemsPerPage);

        model.addAttribute("pageNums",pageNums);

        Arrays.sort(result);

        System.out.println(uri);

        //Get coverUrl for each item
        Arrays.stream(result).parallel().forEach(r -> {
            try {
                r.setCoverUrl(coverService.getCover(artist,r.getTitle()).get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        });


        return CompletableFuture.completedFuture(result);
    }

    // Retrieve a releases track-list with the appropriate snippets if applicable and add to the model
    // Parameters:
    //   artist - name of the artist used in search queries
    //   title - title of release used in search queries
    //   id - MusicBrainz id of a given release to retrieve track-list
    //   model - holds the release related information
    @Async
    public CompletableFuture<Map<TrackEntity,AudioDataEntity>> getReleaseData(String artist, String title, Model model) throws ExecutionException, InterruptedException {

        AudioDataEntity[] snippets = {};

        MediaEntity[] discs = {};

        // Used for assign snippets to each track
        Map<TrackEntity,AudioDataEntity> trackData = new LinkedHashMap<>();

        TrackEntity[] tracks = {};

        //refers to release (album) chosen from release-group (group of album releases)
        ReleaseEntity release = null;

        UriComponents query = null;

        // Get the track-list of a release from MusicBrainz and assign snippets
        try{

            discs = getTrackList(artist,title).get();

            snippets = getSnippets(artist,title).get();

            //Iterate through each track in available discs and assign its appropriate snippet if one exists
            for (MediaEntity disc : discs) {

                tracks = disc.getTracks();

                if (snippets == null || snippets.length == 0) {
                    for (TrackEntity track : tracks) {

                        trackData.put(track, null);

                    }

                } else {

                    for (int i = 0; i < tracks.length; i++) {

                        // To ensure each track is being assigned the correct snippet
                        // match by ISRC or by name
                        // even though both tracks and snippets contain the tracks of an album in order
                        // this is mostly for data integrity

                        // A track can have multiple isrcs so we populate an isrcs array if one exists for a track
                        // for comparison
                        String[] irscs = tracks[i].getRecording().getIsrcs();

                        if (matchIRSCS(irscs, snippets[i].getIsrc()).get()) {

                            trackData.put(tracks[i], snippets[i]);

                        } else if (matchByName(tracks[i].getTitle(), snippets[i].getTitle()).get()) {

                            trackData.put(tracks[i], snippets[i]);

                        } else {

                            trackData.put(tracks[i], null);

                        }


                    }
                }

            }



        } catch (Exception e){

            System.out.println("getReleaseData: " + e.getMessage());
            e.printStackTrace();
        }

        return CompletableFuture.completedFuture(trackData);
    }

    // Returns the track list ( for all discs ) for a given release
    // Parameters:
    // artist: string representation of the artists name
    // title: string representation of the artists release
    public CompletableFuture<MediaEntity[]> getTrackList(String artist, String title){

        UriComponents query = null;

        ReleaseEntity release = null;

        MediaEntity[] discs = {};

        try {

            // Find the release and get its release ID
            query = UriComponentsBuilder.fromUriString(musicbrainzReleaseUrl)
                    .queryParam("query","artist:"+artist+" AND release:"+title)
                    .queryParam("fmt","json")
                    .queryParam("limit",1)
                    .build();

            System.out.println(query.toString());

            release = restClient.get()
                    .uri(query.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(ReleaseDataWrapper.class).getReleaseItems()[0];

            Thread.sleep(rateLimit);

            //Get track-list of release
            query = UriComponentsBuilder.fromUriString(musicbrainzReleaseUrl + release.getId())
                    .queryParam("inc", "recordings+isrcs")
                    .queryParam("fmt", "json")
                    .build();

            discs = restClient.get()
                    .uri(query.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve().body(ReleaseDataWrapper.class)
                    .getMedia();


        } catch (Exception e){

            System.out.println("getTrackList: " + e.getMessage());
        }


        return CompletableFuture.completedFuture(discs);

    }

    // Returns a list of ecommerce and streaming links for a given release
    // Parameters:
    //   releaseID - MusicBrainzId for a release, used for search query
    @Async
    public CompletableFuture<String[]> getReleaseUrls(String releaseId) throws InterruptedException {

        String[] urls = {};

        try {

            UriComponents query = UriComponentsBuilder.fromUriString(musicbrainzurlUrl)
                    .queryParam("query", "targetid:" + releaseId + " AND relationtype=amazon,spotify,deezer,youtube,tidal,soundcloud,apple,cdjapan,tower records")
                    .queryParam("fmt", "json")
                    .build();

            System.out.println(query.toUriString());

            //MusicBrainzs rate limit is 1 request per second
            Thread.sleep(rateLimit);

            //Extract the URL string from each object in the response array
            urls = Arrays.stream(restClient.get()
                    .uri(query.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve().body(ArtistSearchWrapper.class)
                    .getUrls())
                    .map(URLEntity::getResource)
                    .toArray(String[]::new);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return CompletableFuture.completedFuture(urls);

    }

    // Retrieve and set a tracks ISRC, used for Deezer track entities only
    // Parameters:
    //   track - id is used to find the appropriate ISRC
    public void setTrackISRC(AudioDataEntity track) {

        try {
            UriComponents uri = UriComponentsBuilder.fromUriString(deezerTrackUrl+ "/" + track.getId()).build();

            TrackISRCEntity trackMetaData = restClient.get()
                    .uri(uri.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve().body(TrackISRCEntity.class);

            track.setIsrc(trackMetaData.getIsrc());
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    // Match ISRCs of a track to ensure appropriate snippet assignmenet
    // Returns result of comparison
    // Parameters:
    //   mbISRCS - array of all ISRCs assinged to a track ( For track returned by MusicBrainz )
    //   dISRC - the ISRC of a track ( For track returned by Deezer )
    public CompletableFuture<Boolean> matchIRSCS(String[] mbISRCS, String dISRC) throws InterruptedException {

        for(String isrcs :  mbISRCS){

            if(isrcs.compareTo(dISRC) == 0){
                return CompletableFuture.completedFuture(true);
            }

        }
        return CompletableFuture.completedFuture(false);
    }

    // Match the titles of a track to ensure appropriate snippet assignment
    // Returns the result of comparison
    // Parameters:
    //   mbTitle - title of the track returned by MusicBrainz
    //   dTitle - title of the track returned by Deezer
    public CompletableFuture<Boolean> matchByName(String mbTitle, String dTitle){

        return CompletableFuture.completedFuture(dTitle.contains(mbTitle));

    }


    // Retrieve Audio Snippets for an artists release from Deezer
    // Parameters:
    // artist: string representation of the artists name
    // title: string representation of an artists release
    @Async
    public CompletableFuture<AudioDataEntity[]> getSnippets(String artist, String title) throws InterruptedException {

        AudioDataEntity[] snippets = {};

        UriComponents query = null;

        try{


            //Retrieve Album ID
            // The first result will always be the album searched, this is why we only take the first element in the response
            query = UriComponentsBuilder.fromUriString(deezerUrl)
                    .queryParam("q", "artist:" + "\"" + artist + "\"" + " album:" + "\""+ title + "\"").build();

            String albumID = restClient.get()
                    .uri(query.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve().body(DeezerWrapper.class)
                    .getData()[0]
                    .getAlbum()
                    .getId();

            System.out.println(query.toUriString());

            //Use Album ID to retrieve the track list of an album and their individual snippets
            query = UriComponentsBuilder.fromUriString(deezerAlbumUrl + "/" + albumID).build();
            snippets = restClient.get()
                    .uri(query.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve().body(DeezerWrapper.class)
                    .getTracks()
                    .getData();

            System.out.println(query.toUriString());


            // get and set a tracks ISRC for comparison purposes, to ensure that each track is assigned the correct snippet
            Arrays.stream(snippets).parallel().forEach(this::setTrackISRC);


        }catch (Exception e){
            System.out.println("For deezer in AlbumMETADATA:" + e.getMessage());
        }


        return CompletableFuture.completedFuture(snippets);

    }


    // Extracts a release (album) from a release-group
    @Async
    public CompletableFuture<ReleaseEntity> getReleaseInformation(String artist,String title, Model model) throws ExecutionException, InterruptedException {


        String releaseDate = "";

        UriComponents query = UriComponentsBuilder.fromUriString(musicbrainzReleaseUrl)
                .queryParam("query","artist:" + artist + " AND release:" + title)
                .queryParam("fmt", "json")
                .queryParam("limit",1)
                .build();

        System.out.println(query.toUriString());

        //MusicBrainzs rate limit is 1 request per second
        Thread.sleep(rateLimit);

        // As track-lists cannot be retrieved from release-groups in MusicBrainz we first request the releases within a release-group
        // then take the first release to get its ID
        // so that another call can be made to retrieve the track-list
        ReleaseEntity release = restClient.get()
                .uri(query.toString())
                .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                .retrieve()
                .body(ReleaseDataWrapper.class)
                .getReleaseItems()[0];


        releaseDate = release.getDate();


        // If the releaseDate is not null use sub string to extract only the release year
        //objects equals can compare against null (null safe)
        if (Objects.equals(releaseDate, null))
            release.setDate("");
        else
            release.setDate(releaseDate.substring(0, 4));

        return CompletableFuture.completedFuture(release);

    }


}
