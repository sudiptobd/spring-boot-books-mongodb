package org.example.books;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
@Validated
public class BookController {
    @Autowired
    private final BookService bookService;
    private final Map<String, Book> books = new HashMap<>();

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping()
    public ResponseEntity<?> addBook(@Valid @RequestBody Book book) {
        bookService.addBook(book);
        return ResponseEntity.ok(book);
    }

    @PutMapping("/{isbn}")
    public ResponseEntity<?> updateBook(@PathVariable String isbn, @RequestBody Book updatedBook) {
        if (books.containsKey(isbn)) {
            books.put(isbn, updatedBook);
        }
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/{isbn}")
    public void deleteBook(@PathVariable String isbn) {
        books.remove(isbn);
    }

    @GetMapping("/{isbn}")
    public Book getBook(@PathVariable String isbn) {
        return books.get(isbn);
    }

    @GetMapping
    public Collection<Book> getAllBooks() {
        return books.values();
    }

    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books.values()) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }
        return result;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidation(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getAllErrors().stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.joining("; "));
        return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);
    }
}
