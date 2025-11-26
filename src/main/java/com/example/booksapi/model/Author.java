package com.example.booksapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Author {
    private Long id;
    private String name;
    private Integer age;
    private Integer followersNumber;

    public Author(Long id, String name) {
        this.id = id;
        this.name = name;
        this.followersNumber = 0;
    }
}
