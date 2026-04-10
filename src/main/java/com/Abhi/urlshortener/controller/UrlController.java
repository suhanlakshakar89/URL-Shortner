package com.Abhi.urlshortener.controller;

import com.Abhi.urlshortener.service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlController {

    @Autowired
    private UrlService service;

    // Add this simple record/class
    record ShortenRequest(String url) {
    }

    // Shorten API
    // @PostMapping("/shorten")
    // public String shortenUrl(@RequestBody ShortenRequest req) {
    // return service.createShortUrl(req.url());
    // }

    @PostMapping("/shorten")
    public String shortenUrl(@RequestBody java.util.Map<String, String> body) {
        return service.createShortUrl(body.get("url"));
    }

    // Redirect API
    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        String url = service.getOriginalUrl(code);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(url))
                .build();
    }
}