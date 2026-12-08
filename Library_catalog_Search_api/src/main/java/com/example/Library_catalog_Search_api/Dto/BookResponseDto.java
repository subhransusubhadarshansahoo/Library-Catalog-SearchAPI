package com.example.Library_catalog_Search_api.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BookResponseDto {
    private Long id;

    private String  title;

    private String authorName;

    private Long availableCopies;

    private Long TotalCopies;

}
