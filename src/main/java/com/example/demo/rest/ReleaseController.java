package com.example.demo.rest;


import com.example.demo.entity.musicbrainzentities.ReleaseEntity;
import com.example.demo.service.CoverService;
import com.example.demo.service.ReleaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

//Manages all request made to the release resouce
@Controller
@RequestMapping("/v1/release")
public class ReleaseController {

    @Autowired
    private ReleaseService releaseService;

    @Autowired
    private CoverService coverService;


    // Returns the initial release page of a given release
    @GetMapping("/data")
    public String artist_release() {





        return "release_page";
    }



    @GetMapping("/result")
    public String artist_releases() {



        return "release_result";
    }


    // Returns an HTML fragment ( of the webpage ) that contains the cover of a given release
    // Parameters:
    // title - the name of the release sent in the GET request
    // artist - the name of the artist sent in the GET request
    // model - stores the cover of the release
    @GetMapping("/fragments/fr_view1")
    public String view1Fragment(@RequestParam(required = false, name="title") String title,
                                @RequestParam(required = false, name = "artist") String artist, Model model) throws ExecutionException, InterruptedException {



        model.addAttribute("cover", coverService.getCover(artist,title).get());


        return "fragments/release_page_fragments :: fr_view1";
    }

    // Returns an HTML fragment ( of the webpage ) that contains the tracklist of a release and accompanying snippets if
    // available
    // Parameters:
    // title - name of the release sent in the GET request
    // artist - name of the artist sent in the GET request
    @GetMapping("/fragments/fr_view2")
    public String view2Fragment(@RequestParam(required = false, name="title") String title,
                                @RequestParam(required = false, name = "artist") String artist,
                                Model model) throws ExecutionException, InterruptedException {


        model.addAttribute("tracks",releaseService.getReleaseData(artist,title,model).get());

        return"fragments/release_page_fragments :: fr_view2";
    }


    // Returns an HTML fragment ( of the webpage ) that contains the release information of a given release such as its
    // release date and the ecommerce and/or streaming URLs tied to the release
    // Parameters:
    // title - the name of the release sent in the GET request
    // model - stores the release information and URLs
    @GetMapping("/fragments/fr_view3")
    public String view3Fragment(@RequestParam(required = true, name="title") String title, @RequestParam(required = true, name = "artist") String artist, Model model) throws ExecutionException, InterruptedException {


        ReleaseEntity release = releaseService.getReleaseInformation(artist,title,model).get();

        model.addAttribute("urls", releaseService.getReleaseUrls(release.getId()).get());

        model.addAttribute("releaseName", release.getTitle());
        model.addAttribute("releaseDate", release.getDate());




        return "fragments/release_page_fragments :: fr_view3";
    }



    // Handles a get request to retrieve an artists' discography
    // Returns HTML file rendered with the appropriate data
    // Parameters:
    //   page - refers to the current page number
    //   id - artists MusicBrainz ID
    //   artist - name of artist
    @GetMapping("/fragments/fr_view4")
    public String view4Fragment(@RequestParam(name = "page") int page, @RequestParam(name = "id") String id, @RequestParam(name = "artist") String artist, @RequestParam(name = "type") String type, Model model) throws ExecutionException, InterruptedException{

        model.addAttribute("releases", releaseService.getReleases(id,artist,type,page,model).get());

        return "fragments/release_result_fragments :: fr_view4";

    }

}
