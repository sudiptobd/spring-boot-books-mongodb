package org.example.books;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private final BookRepository repo;
    public BookService(BookRepository repo) { this.repo = repo; }

    public void addBook(Book book) { repo.addBook(book); }
    public void updateBook(Book book) { repo.updateBook(book); }
    public Book getBook(String isbn) { return repo.getBook(isbn); }
    public List<Book> getAllBooks() { return repo.getAllBooks(); }
    public void deleteBook(String isbn) { repo.deleteBook(isbn); }
    public List<Book> searchBooks(String author) { return repo.searchByAuthor(author); }
    public BookResponseDTO createBook(BookDTO bookDto) {
        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setAuthor(bookDto.getAuthor());
        book.setPrice(bookDto.getPrice());
        book.setIsbn(bookDto.getIsbn());

        Book saved = repo.save(book);
        return new BookResponseDTO(saved.getId(), saved.getTitle(), saved.getAuthor(),
                saved.getPrice(), saved.getIsbn());
    }

}

