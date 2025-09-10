package com.Assesment.Backend.Controller;

import com.Assesment.Backend.DataModels.Book;
import com.Assesment.Backend.Service.LibraryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    
    @Autowired
    private LibraryService libraryService;

    @PostMapping
    public ResponseEntity<Book> registerBook(@Valid @RequestBody Book book) {
        Book savedBook = libraryService.registerBook(book);
        return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return libraryService.getAllBooks();
    }

    @GetMapping("/available")
    public List<Book> getAvailableBooks() {
        return libraryService.getAvailableBooks();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookById(@PathVariable Long id) {
        return libraryService.getBookById(id)
                .map(book -> new ResponseEntity<>(book, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PostMapping("/{bookId}/borrow/{borrowerId}")
    public ResponseEntity<?> borrowBook(@PathVariable Long bookId, @PathVariable Long borrowerId) {
        try {
            var borrowRecord = libraryService.borrowBook(bookId, borrowerId);
            return new ResponseEntity<>("Book borrowed successfully. Borrow ID: " + borrowRecord.getId(), HttpStatus.OK);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/{bookId}/return")
    public ResponseEntity<?> returnBook(@PathVariable Long bookId) {
        try {
            var borrowRecord = libraryService.returnBook(bookId);
            return new ResponseEntity<>("Book returned successfully. Return date: " + borrowRecord.getReturnDate(), HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
