package com.example.Library_catalog_Search_api.Dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class BookDto {


    Long id;

    @NotBlank(message = "title is required")
    @Size(min = 5,max = 120,message = "size must be between 5 to 120 character")

    private String  title;


    @NotBlank(message = "isbn is required")
    //not blank annotation is only applicable on text type data
    private String isbn;


  @NotNull(message = "publication year is required")
    private LocalDate publication_year;


@Positive(message = "total copies must be greater than 0")
    private Long totalCopies;
@Positive(message = "available copies must be greater than 0")
    private Long availableCopies;

     @NotNull(message = "author id is required")
    private long authorId;





}
