package com.example.Library_catalog_Search_api.Controller;

import com.example.Library_catalog_Search_api.entity.Author;
import com.example.Library_catalog_Search_api.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {


    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

        @PostMapping
    public ResponseEntity<Author>  create(@Valid @RequestBody Author author){

        return ResponseEntity.status(HttpStatus.CREATED).body(authorService.save(author));

    }
}
