package com.library;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    private Author savedAuthor;

    @BeforeEach
    void setUp() {
        Author author = new Author("Test Author", "India", 1980);
        savedAuthor = authorRepository.save(author);

        Book book = new Book("Test Book", "TEST123", "Fiction", 2020, 299.0, savedAuthor);
        bookRepository.save(book);
    }

    @Test
    void testSaveBook() {
        Book newBook = new Book("New Book", "NEW001", "Drama", 2024, 199.0, savedAuthor);
        Book saved = bookRepository.save(newBook);
        assertNotNull(saved.getId());
        assertEquals("New Book", saved.getTitle());
    }

    @Test
    void testFindByIsbn() {
        Book book = bookRepository.findByIsbn("TEST123");
        assertNotNull(book);
        assertEquals("Test Book", book.getTitle());
    }

    @Test
    void testInnerJoinQuery() {
        List<BookAuthorDTO> result = bookRepository.findAllBooksWithAuthors();
        assertFalse(result.isEmpty());
        assertEquals("Test Book", result.get(0).getBookTitle());
        assertEquals("Test Author", result.get(0).getAuthorName());
    }
}
