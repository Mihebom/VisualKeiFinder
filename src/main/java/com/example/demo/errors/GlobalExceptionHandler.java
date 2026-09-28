package com.example.demo.errors;

import com.sun.net.httpserver.HttpServer;
import org.springframework.boot.jackson.autoconfigure.JsonMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpServerErrorException;
import tools.jackson.databind.DeserializationFeature;

@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler
    public String handleException(Exception e) {

        return "fragments/error_fragments :: fr_view1";
    }

    // HTTPServerErrors are thrown when the MusicBrainz servers are busy or the rate limit has been reached
    // this method handles the exception and returns an appropriate response
    @ExceptionHandler
    public String handleException(HttpServerErrorException e) {

        return "fragments/error_fragments :: fr_view2";
    }




}

