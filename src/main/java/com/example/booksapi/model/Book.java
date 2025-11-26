package com.example.booksapi.model;

import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    @Setter
    @Getter
    private Long id;
    @Getter
    private String title;
    @Getter
    private String author;
    @Getter
    private LocalDate publicationDate;
    private String type;

}
