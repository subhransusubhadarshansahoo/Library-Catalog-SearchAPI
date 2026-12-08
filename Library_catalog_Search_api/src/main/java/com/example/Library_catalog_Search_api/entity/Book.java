package com.example.Library_catalog_Search_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@Entity
@ToString
public class Book {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
@NotBlank(message = "title must be required")
@Size(min = 5,max = 120,message = "size must be between 20 to 120 character")

private String  title;

    @Column(unique = true)
    @NotBlank
    private String isbn;

    private LocalDate publication_year;



    private Long totalCopies;

    private Long availableCopies;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn
            (name = "author_id")
    private Author author;
}
