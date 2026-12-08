package com.example.Library_catalog_Search_api.specification;

import com.example.Library_catalog_Search_api.Dto.BooksFilterDto;
import com.example.Library_catalog_Search_api.entity.Author;
import com.example.Library_catalog_Search_api.entity.Book;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public class BooksSpecification  {

    public static Specification<Book> filterBooks(BooksFilterDto bf){

        Specification<Book> specification=((root, query, cb )->{

            List<Predicate> predicates=new ArrayList<>();
              if(bf.getKeyword()!=null){

                  Predicate title = cb.like(root.get("title"), "%" + bf.getKeyword() + "%");
                  predicates.add(title);
              }

              if(bf.getAuthorId()!=null){
                  Join<Author, Book> author = root.join("author");

                  Predicate id = cb.equal(author.get("id"), bf.getAuthorId());
                  predicates.add(id);
              }

              if(bf.getAvailableOnly()!=null && bf.getAvailableOnly()){

                  Predicate availableCopies = cb.greaterThan(root.get("availableCopies"), 0);

                  predicates.add(availableCopies);
              }

              if(bf.getAvailableOnly()!=null&&!bf.getAvailableOnly()){
                 Predicate notAvailable= cb.equal(root.get("availableCopies"),0);

                 predicates.add(notAvailable);
              }


    return   cb.and(predicates.toArray(new Predicate[0]));

        } );


        return specification;
    }



}
