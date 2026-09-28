package com.example.demo.rest;

import com.example.demo.entity.lastfmentities.ArtistLastFMEntity;
import com.example.demo.entity.lastfmentities.LastFMWrapper;
import com.example.demo.service.CoverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;

// Allows make sure to make a / (default) mapping for application
// as this is where the server will start the application from
// it should hold the starting page of your application
// This class manages the landing page of this application
@Controller
@RequestMapping("/")
public class HomeController {

    @Value("${api.key}")
    private String apiKey;

    @Value("${lastfm.url}")
    private String lastfmUrl;

    private final RestClient restClient = RestClient.create();

    @Autowired
    private CoverService coverService;

    @RequestMapping("/")
    public String home(Model model){

        getTopArtists(model);

        return "home_page";
    }



    //Adds a list of the top visual kei artists to a model
    // Parameters:
    //   model - the model to add the list to
    public void getTopArtists(Model model) {


        ArtistLastFMEntity[] artists = null;

        try {

            //The first artist in this list is non-vkei, to ignore it the limit is 11
            UriComponents query = UriComponentsBuilder.fromUriString(lastfmUrl).queryParam("method", "tag.gettopartists")
                    .queryParam("tag", "visual kei")
                    .queryParam("api_key", apiKey)
                    .queryParam("limit", 11)
                    .queryParam("format", "json")
                    .build();


            artists = restClient.get()
                    .uri(query.toUriString())
                    .headers(a -> a.add("User-Agent","Vkei-Finder/1.0.0 ( ichigofan207@gmail.com )"))
                    .retrieve()
                    .body(LastFMWrapper.class).getTopArtists().getArtistLastFMEntity();

            //Offset the starting position by 1 to only retrieve visual kei artists
            artists = Arrays.copyOfRange(artists, 1, artists.length);

            Arrays.stream(artists).parallel().forEach(artist -> {

                try {
                   artist.setCoverImg(coverService.getCover(artist).get());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                }

            });

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        model.addAttribute("artists", artists);


    }

}
