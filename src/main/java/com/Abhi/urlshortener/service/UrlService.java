package com.Abhi.urlshortener.service;

import com.Abhi.urlshortener.model.Url;
import com.Abhi.urlshortener.repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;

    // Generate short code
    private String generateShortCode() {
        String code;
        do {
            code = UUID.randomUUID().toString().substring(0, 6);
        } while (repository.findByShortCode(code).isPresent());
        return code;
    }

    // Create short URL
    public String createShortUrl(String longUrl) {
        String code = generateShortCode();

        Url url = new Url(code, longUrl);
        repository.save(url);

        return "http://localhost:8080/" + code;
    }

    // Get original URL
    public String getOriginalUrl(String code) {
        Optional<Url> url = repository.findByShortCode(code);

        if (url.isPresent()) {
            return url.get().getLongUrl();
        } else {
            throw new RuntimeException("URL not found");
        }
    }
}