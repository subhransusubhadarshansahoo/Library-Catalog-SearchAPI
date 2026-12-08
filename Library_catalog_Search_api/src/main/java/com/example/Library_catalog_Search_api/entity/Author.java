package com.example.Library_catalog_Search_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
  @NotBlank(message = "name must  be required")
    private String name;

    @CreationTimestamp   //automatically fill the value when the entry will save in the database
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
