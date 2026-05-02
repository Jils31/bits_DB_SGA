package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataPopulator {

    @Bean
    public CommandLineRunner loadData(AuthorRepository authorRepo, BookRepository bookRepo) {
        return args -> {
            if (authorRepo.count() > 0) return; // skip if already populated

            // 10 Authors
            List<Author> authors = Arrays.asList(
                    new Author("J.K. Rowling", "United Kingdom", 1965),
                    new Author("George R.R. Martin", "United States", 1948),
                    new Author("Chetan Bhagat", "India", 1974),
                    new Author("Haruki Murakami", "Japan", 1949),
                    new Author("Stephen King", "United States", 1947),
                    new Author("Agatha Christie", "United Kingdom", 1890),
                    new Author("Paulo Coelho", "Brazil", 1947),
                    new Author("Ruskin Bond", "India", 1934),
                    new Author("Dan Brown", "United States", 1964),
                    new Author("Arundhati Roy", "India", 1961)
            );
            authorRepo.saveAll(authors);

            // 10 Books, each linked to one of the authors
            List<Book> books = Arrays.asList(
                    new Book("Harry Potter and the Sorcerer's Stone", "9780747532699", "Fantasy", 1997, 499.0, authors.get(0)),
                    new Book("A Game of Thrones", "9780553103540", "Fantasy", 1996, 699.0, authors.get(1)),
                    new Book("Five Point Someone", "9788129104595", "Fiction", 2004, 199.0, authors.get(2)),
                    new Book("Norwegian Wood", "9780375704024", "Fiction", 1987, 450.0, authors.get(3)),
                    new Book("The Shining", "9780307743657", "Horror", 1977, 550.0, authors.get(4)),
                    new Book("Murder on the Orient Express", "9780062073501", "Mystery", 1934, 350.0, authors.get(5)),
                    new Book("The Alchemist", "9780062315007", "Fiction", 1988, 299.0, authors.get(6)),
                    new Book("The Blue Umbrella", "9780143335993", "Children", 1980, 150.0, authors.get(7)),
                    new Book("The Da Vinci Code", "9780307474278", "Thriller", 2003, 599.0, authors.get(8)),
                    new Book("The God of Small Things", "9780812979657", "Fiction", 1997, 399.0, authors.get(9))
            );
            bookRepo.saveAll(books);

            System.out.println(">>> Sample data populated: " + authorRepo.count() + " authors, " + bookRepo.count() + " books");
        };
    }
}
