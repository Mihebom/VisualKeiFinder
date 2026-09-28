package com.example.demo.service;

import com.example.demo.entity.lastfmentities.AlbumInfoEntity;
import com.example.demo.entity.lastfmentities.ArtistLastFMEntity;
import com.example.demo.entity.lastfmentities.ImageEntity;
import com.example.demo.entity.lastfmentities.LastFMWrapper;
import com.example.demo.entity.musicbrainzentities.ArtistEntity;
import com.example.demo.entity.musicbrainzentities.ReleaseDataWrapper;
import com.example.demo.entity.musicbrainzentities.ReleaseGroupEntity;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.Objects;
import java.util.Random;
import java.util.concurrent.CompletableFuture;

@Service
public class CoverService {

    @Value("${api.key}")
    private String apiKey;

    @Value("${lastfm.url}")
    private String lastfmUrl;

    private RestClient restClient = RestClient.create();



    // retrieves the cover belonging to a release
    // Returns the url of cover
    // Parameters:
    //   releaseTitle - the name of the release
    //   artist - artist of the release
    //   size - relates to the size of the cover e.g. 0 = small
    //   sizing goes from 0 to 4 (4 is the largest image size)
    @Async
    public CompletableFuture<String> getCover(String releaseTitle, String artist, int size) throws InterruptedException {

        ImageEntity image = null;

        String imgUrl = "";

        RestTemplate restTemplate = new RestTemplate();

        UriComponents query = UriComponentsBuilder.fromUriString(lastfmUrl)
                .queryParam("method", "album.getinfo")
                .queryParam("api_key",apiKey)
                .queryParam("artist",artist)
                .queryParam("album", releaseTitle)
                .queryParam("format","json" )
                .build();

        try{
            image = restTemplate.getForEntity(query.toUriString(), LastFMWrapper.class).getBody().getAlbumInfoEntity().getImage()[size];
            imgUrl = image.getUrl();

        } catch (Exception e) {
            System.out.println("From Class (" + this.getClass().getName() + ") method = getCovers(String releaseTitle, String artist, int size) :" + " no cover found");
        }


        return CompletableFuture.completedFuture(imgUrl);

    }


    // For MusicBrainz artists
    // gets top album of artist and extracts its cover to be used as artists cover in search results
    // Parameters:
    //   a - the artist to set the cover image to
    @Async
    public CompletableFuture<String> getCover(ArtistEntity a) throws InterruptedException {


        String imgUrl = "";

        //Try getting the cover image, if unsuccessful and empty string is sent as a response
        try {
            UriComponents query = null;

            query = UriComponentsBuilder.fromUriString(lastfmUrl)
                    .queryParam("method","artist.gettopalbums")
                    .queryParam("artist",a.getName())
                    .queryParam("api_key",apiKey)
                    .queryParam("limit",1)
                    .queryParam("format","json")
                    .build();

            AlbumInfoEntity album = restClient.get()
                    .uri(query.toString())
                    .headers(h -> h.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(LastFMWrapper.class).getTopAlbum().getAlbums()[0];

            imgUrl = album.getImage()[3].getUrl();


            // If the img url is null,
            // try doing another search using the mbid of the artist in case the search name did not work
            if(imgUrl.isEmpty()){

                query = UriComponentsBuilder.fromUriString(lastfmUrl)
                        .queryParam("method","artist.gettopalbums")
                        .queryParam("mbid",a.getId())
                        .queryParam("api_key",apiKey)
                        .queryParam("limit",1)
                        .queryParam("format","json")
                        .build();

                 album = restClient.get()
                        .uri(query.toString())
                        .headers(h -> h.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                        .retrieve()
                        .body(LastFMWrapper.class).getTopAlbum().getAlbums()[0];

                imgUrl = album.getImage()[3].getUrl();

            }

        } catch (RuntimeException e) {
            System.out.println("From Class (" + this.getClass().getName() + ") method = getCovers(ArtistEntity a) :" + " no cover found");
        }

        return  CompletableFuture.completedFuture(imgUrl);
    }


    // For LastFM artists
    // Works the same as the above
    @Async
    public CompletableFuture<String> getCover(ArtistLastFMEntity a) throws InterruptedException {

        String imgUrl = "";

        //get the cover image, if unsuccessful and empty string is sent as a response
        try {

            UriComponents query = null;

            query = UriComponentsBuilder.fromUriString(lastfmUrl)
                    .queryParam("method","artist.gettopalbums")
                    .queryParam("artist",a.getName())
                    .queryParam("api_key",apiKey)
                    .queryParam("limit",1)
                    .queryParam("format","json")
                    .build();

            AlbumInfoEntity album = restClient.get()
                    .uri(query.toString())
                    .headers(h -> h.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(LastFMWrapper.class).getTopAlbum().getAlbums()[0];

            imgUrl = album.getImage()[3].getUrl();

        }  catch (RuntimeException e) {
            System.out.println("From Class (" + this.getClass().getName() + ") method = getCovers(ArtistLastFMEntity a) :" + " no cover found");
        }

        return  CompletableFuture.completedFuture(imgUrl);
    }


    // Finds the cover image for a given album release
    // Returns the url to the cover image
    // Parameters:
    //   artistName - the artist name used in search request
    //   releaseTitle - the album release name used in search request
    @Async
    public CompletableFuture<String> getCover(String artistName, String releaseTitle) throws RuntimeException, InterruptedException {

        ImageEntity image = null;

        String imgUrl = "";

        try{

            UriComponents query = UriComponentsBuilder.fromUriString(lastfmUrl)
                    .queryParam("method", "album.getinfo")
                    .queryParam("api_key",apiKey)
                    .queryParam("artist",artistName)
                    .queryParam("album", releaseTitle)
                    .queryParam("format","json" )
                    .build();

            //Each index indicates the size of an image e.g. 0 = small, it goes up to 4 which is mega
            image = restClient.get()
                    .uri(query.toString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve().body(LastFMWrapper.class).getAlbumInfoEntity().getImage()[3];

            imgUrl = image.getUrl();

        } catch (RuntimeException e) {

            System.out.println("From Class (" + this.getClass().getName() + ") method = getCovers(String artistName, String releaseTitle) :" + " no cover found");
        }

        return CompletableFuture.completedFuture(imgUrl);
    }


    ///to comment later
    // searches for album related to artists, picks a random album and, uses that album cover as the artist page cover
    @Async
    public CompletableFuture<String> getCover(String artistName) throws RuntimeException, InterruptedException {

        String img = "";

        try {
            UriComponents uri = UriComponentsBuilder.fromUriString(lastfmUrl)
                    .queryParam("method", "album.search")
                    .queryParam("album",artistName)
                    .queryParam("api_key",apiKey)
                    .queryParam("limit",5)
                    .queryParam("format","json")
                    .build();

            AlbumInfoEntity[] albums = restClient.get()
                    .uri(uri.toString())
                    .headers(h -> h.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(LastFMWrapper.class).getResults().getAlbumMatches().getAlbums();

            //pick a random album and retrieve the cover
            img = albums[new Random().nextInt(0,albums.length)].getImage()[3].getUrl();

        } catch (RuntimeException e) {

            System.out.println("From Class (" + this.getClass().getName() + ") method = getCovers(String artistName) :" + " no cover found");
        }



        return  CompletableFuture.completedFuture(img);
    }
}
