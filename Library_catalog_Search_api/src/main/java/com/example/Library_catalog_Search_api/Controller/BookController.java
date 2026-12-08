package com.example.Library_catalog_Search_api.Controller;

import com.example.Library_catalog_Search_api.Dto.BookDto;
import com.example.Library_catalog_Search_api.Dto.BookResponseDto;
import com.example.Library_catalog_Search_api.Dto.BooksFilterDto;
import com.example.Library_catalog_Search_api.entity.Book;
import com.example.Library_catalog_Search_api.service.BookService;

import jakarta.validation.Valid;

import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
private final BookService bookService;
    public BookController(BookService bookService) {

        this.bookService=bookService;
    }

    @PostMapping()
    public ResponseEntity<String> addBook(@Valid @RequestBody BookDto bookDto){

        bookService.add(bookDto);

     return ResponseEntity.status(HttpStatus.CREATED).body("book has been added successfully");

    }


    @GetMapping
    public ResponseEntity<List<BookResponseDto>> getBooks
            (BooksFilterDto booksFilterDto,@RequestParam(required = false,defaultValue = "1"
            ) int pageSize,@RequestParam(required = false,defaultValue = "1") int pageNo){

        if(pageSize>50){
            pageSize=50;
        }
        PageRequest pageRequest = PageRequest.of(pageNo-1, pageSize);

        return ResponseEntity.ok(bookService.getBooks(booksFilterDto,pageRequest));
    }
}
