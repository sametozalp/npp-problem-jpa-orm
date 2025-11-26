package com.ozalp.npp.dataAccess;

import com.ozalp.npp.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    // JOIN FETCH İLE TEK SORGU
    @Query("select a from Author a join fetch a.books")
    List<Author> findAllAuthorsWithBooks();

}