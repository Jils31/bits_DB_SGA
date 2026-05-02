package com.library.repository;

import com.library.entity.Book;
import com.library.entity.BookAuthorDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Custom query method that performs an INNER JOIN between Book and Author
     * and returns the combined result as a DTO.
     */
    @Query("SELECT new com.library.entity.BookAuthorDTO(" +
            "b.id, b.title, b.genre, b.price, a.name, a.country) " +
            "FROM Book b INNER JOIN b.author a " +
            "ORDER BY b.title ASC")
    List<BookAuthorDTO> findAllBooksWithAuthors();

    /**
     * Native SQL inner join query as an alternative example.
     */
    @Query(value = "SELECT b.id AS bookId, b.title AS bookTitle, b.genre AS genre, " +
            "b.price AS price, a.name AS authorName, a.country AS authorCountry " +
            "FROM books b INNER JOIN authors a ON b.author_id = a.id",
            nativeQuery = true)
    List<Object[]> findBooksWithAuthorsNative();

    Book findByIsbn(String isbn);
}
