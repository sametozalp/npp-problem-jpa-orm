package com.ozalp.npp;

import com.ozalp.npp.dataAccess.AuthorRepository;
import com.ozalp.npp.dataAccess.BookRepository;
import com.ozalp.npp.entities.Author;
import com.ozalp.npp.entities.Book;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class NppApplication implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    public NppApplication(AuthorRepository authorRepository, BookRepository bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(NppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (authorRepository.count() == 0) {
            Author rowling = new Author();
            rowling.setName("J. K. Rowling");

            Author martin = new Author();
            martin.setName("George R. R. Martin");

            Author tolkien = new Author();
            tolkien.setName("J. R. R. Tolkien");

            Author king = new Author();
            king.setName("Stephen King");

            Author christie = new Author();
            christie.setName("Agatha Christie");

            List<Book> books = new ArrayList<>(
                    List.of(
                            new Book("Harry Potter and the Sorcerer's Stone", rowling),
                            new Book("Harry Potter and the Chamber of Secrets", rowling),
                            new Book("Harry Potter and the Prisoner of Azkaban", rowling),
                            new Book("Harry Potter and the Sorcerer's Stone", rowling),
                            new Book("A Game of Thrones", martin),
                            new Book("A Clash of Kings", martin),
                            new Book("A Storm of Swords", martin),
                            new Book("The Hobbit", tolkien),
                            new Book("The Fellowship of the Ring", tolkien),
                            new Book("The Two Towers", tolkien),
                            new Book("The Return of the King", tolkien),
                            new Book("The Shining", king),
                            new Book("It", king),
                            new Book("Murder on the Orient Express", christie),
                            new Book("And Then There Were None", christie))
            );

            authorRepository.saveAll(List.of(rowling, martin, tolkien, king, christie));
            bookRepository.saveAll(books);
        }
    }
}
