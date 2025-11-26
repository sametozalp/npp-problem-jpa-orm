package com.ozalp.npp.dataAccess;

import com.ozalp.npp.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

}