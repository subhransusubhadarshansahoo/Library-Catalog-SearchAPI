package com.example.Library_catalog_Search_api.repository;

import com.example.Library_catalog_Search_api.entity.Author;
import org.hibernate.sql.ast.tree.expression.JdbcParameter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository  extends JpaRepository<Author,Long> {
    boolean existsByName(String name);
}
