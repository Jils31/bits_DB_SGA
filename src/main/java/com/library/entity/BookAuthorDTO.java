package com.library.entity;

public class BookAuthorDTO {

    private Long bookId;
    private String bookTitle;
    private String genre;
    private Double price;
    private String authorName;
    private String authorCountry;

    public BookAuthorDTO(Long bookId, String bookTitle, String genre, Double price,
                         String authorName, String authorCountry) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.genre = genre;
        this.price = price;
        this.authorName = authorName;
        this.authorCountry = authorCountry;
    }

    // Getters and Setters
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }

    public String getAuthorCountry() { return authorCountry; }
    public void setAuthorCountry(String authorCountry) { this.authorCountry = authorCountry; }
}
