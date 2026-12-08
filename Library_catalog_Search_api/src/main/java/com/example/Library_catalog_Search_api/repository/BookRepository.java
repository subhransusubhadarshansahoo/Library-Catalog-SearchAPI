package com.example.Library_catalog_Search_api.repository;

import com.example.Library_catalog_Search_api.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BookRepository extends JpaRepository<Book,Long>, JpaSpecificationExecutor<Book> {
    boolean existsByIsbn(String isbn);
//    @Query(
//            """
//                select b from Book b
//                join fetch b.author
//                                      """
//     )
//    List<Book> findAllByJoin();

@EntityGraph(attributePaths = "author")
Page<Book> findAll(Specification<Book> bookSpecification, Pageable pageable);

}



