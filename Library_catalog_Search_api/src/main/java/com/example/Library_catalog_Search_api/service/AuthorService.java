package com.example.Library_catalog_Search_api.service;

import com.example.Library_catalog_Search_api.Exception.DuplicateValueException;
import com.example.Library_catalog_Search_api.entity.Author;
import com.example.Library_catalog_Search_api.repository.AuthorRepository;

import org.springframework.stereotype.Service;

@Service
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public Author save(Author author) {

        if(authorRepository.existsByName(author.getName())){
            throw  new DuplicateValueException("author with the given name already exist");
        }
        return  authorRepository.save(author);
    }
}
