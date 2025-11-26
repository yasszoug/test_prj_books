package com.example.booksapi.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class ExternalBookService {
    private final RestTemplate rest = new RestTemplate();
    private static final String OPENLIB_URL = "https://openlibrary.org/api/books?format=json&jscmd=data&bibkeys=ISBN:%s";

    public Map<String, Object> fetchByIsbn(String isbn) {
        String url = String.format(OPENLIB_URL, isbn);
        ResponseEntity<Map> resp = rest.getForEntity(url, Map.class);
        return resp.getBody();
    }
}
