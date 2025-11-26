package com.ozalp.npp.controllers;

import com.ozalp.npp.dataAccess.AuthorRepository;
import com.ozalp.npp.entities.Author;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorRepository authorRepository;

    public AuthorController(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    // N+1 problemi yaşanan endpoint
    @GetMapping
    public List<Author> getAuthors() {
        return authorRepository.findAll();
    }

    // N+1 çözülmüş endpoint
    @GetMapping("/fetch")
    public List<Author> getAuthorsFetch() {
        return authorRepository.findAllAuthorsWithBooks();
    }
}
