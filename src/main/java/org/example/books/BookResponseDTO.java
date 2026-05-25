package org.example.books;

public class BookResponseDTO {

    private String id;
    private String title;
    private String author;
    private String isbn;
    private double price;
    private String category;

    public BookResponseDTO(String title, String author, String isbn, double price, String id) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.id = id;
    }

    public BookResponseDTO() {
    }
}
