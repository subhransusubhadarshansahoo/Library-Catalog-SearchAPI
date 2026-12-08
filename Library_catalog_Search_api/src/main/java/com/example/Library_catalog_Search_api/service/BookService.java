package com.example.Library_catalog_Search_api.service;

import com.example.Library_catalog_Search_api.Dto.BookDto;
import com.example.Library_catalog_Search_api.Dto.BookResponseDto;
import com.example.Library_catalog_Search_api.Dto.BooksFilterDto;
import com.example.Library_catalog_Search_api.Exception.DuplicateValueException;
import com.example.Library_catalog_Search_api.Exception.InvalidRequestException;
import com.example.Library_catalog_Search_api.Exception.ResourceNotFoundException;
import com.example.Library_catalog_Search_api.entity.Author;
import com.example.Library_catalog_Search_api.entity.Book;
import com.example.Library_catalog_Search_api.repository.AuthorRepository;
import com.example.Library_catalog_Search_api.repository.BookRepository;
import com.example.Library_catalog_Search_api.specification.BooksSpecification;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookService {
private final BookRepository bookRepository;

private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository,AuthorRepository authorRepository) {
        this.bookRepository=bookRepository;
        this.authorRepository=authorRepository;
    }

    public void add(BookDto bookDto) {

            Author author= authorRepository.findById(bookDto.getAuthorId())
                     .orElseThrow(()->new ResourceNotFoundException("authore with the given id is not available"));


       if(bookRepository.existsByIsbn(bookDto.getIsbn())){
           throw new DuplicateValueException("duplicate isbn found");
       }

       if(bookDto.getAvailableCopies()>bookDto.getTotalCopies()){
           throw  new InvalidRequestException("available books can not be greater than total copies");
       }

       Book book=new Book();

       book.setAuthor(author);
       book.setIsbn(bookDto.getIsbn());
       book.setTitle(bookDto.getTitle());
       book.setAvailableCopies(bookDto.getAvailableCopies());
       book.setTotalCopies(bookDto.getTotalCopies());
       book.setPublication_year(bookDto.getPublication_year());

        Book save = bookRepository.save(book);






    }



    public List<BookResponseDto> mapToDto(Page<Book> book){

        List<BookResponseDto> bookResponseDto=new ArrayList<>();


        for (Book b:book){
            BookResponseDto  bookDto=new BookResponseDto();

            bookDto.setId(b.getId());

            bookDto.setTitle(b.getTitle());
            bookDto.setAvailableCopies(b.getAvailableCopies());
            bookDto.setTotalCopies(b.getTotalCopies());

            System.out.println(b.getAuthor().getName());
            bookDto.setAuthorName(b.getAuthor().getName());
            bookResponseDto.add(bookDto);


        }


        System.out.println("page information");

        System.out.println(book.getTotalPages());
        System.out.println(book.getTotalElements());

        return   bookResponseDto;
    }

    public List<BookResponseDto>getBooks(BooksFilterDto booksFilterDto, PageRequest pageRequest) {

        Specification<Book> specification= BooksSpecification.filterBooks(booksFilterDto);


      Page<Book> books=bookRepository.findAll(specification,pageRequest);
        List<BookResponseDto> bookResponseDto=  mapToDto(books);




return  bookResponseDto;
    }


}
