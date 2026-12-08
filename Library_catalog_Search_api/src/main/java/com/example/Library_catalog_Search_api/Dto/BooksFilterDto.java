package com.example.Library_catalog_Search_api.Dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class BooksFilterDto {

     private String  keyword;

     private Long authorId;

     private Boolean availableOnly;
}
