package com.example.booksapi;

import com.example.booksapi.model.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class BookControllerTest {
    @Autowired
    private MockMvc mvc;
    @Autowired
    private ObjectMapper om;

    private final String KEY = "aedz-151-ftyh-554";

    @Test
    public void createAndGetBook() throws Exception {
        Book b = new Book(null, "Test Title", "George Orwell", LocalDate.of(2020,1,1), "Fiction");
        String json = om.writeValueAsString(b);

        mvc.perform(post("/api/books").contentType(MediaType.APPLICATION_JSON).content(json).header("api-key", KEY))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("Test Title"));

        mvc.perform(get("/api/books/1/rating").header("api-key", KEY))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.rating").exists());
    }

    @Test
    public void unauthorizedIfNoKey() throws Exception {
        mvc.perform(get("/api/books/1"))
                .andExpect(status().isUnauthorized());
    }
}
