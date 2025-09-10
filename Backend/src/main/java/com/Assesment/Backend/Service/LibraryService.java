package com.Assesment.Backend.Service;

import com.Assesment.Backend.DataModels.Book;
import com.Assesment.Backend.DataModels.BorrowRecord;
import com.Assesment.Backend.DataModels.Borrower;
import com.Assesment.Backend.Repository.BookRepository;
import com.Assesment.Backend.Repository.BorrowRecordRepository;
import com.Assesment.Backend.Repository.BorrowerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class LibraryService {
    
    @Autowired
    private BookRepository bookRepository;
    
    @Autowired
    private BorrowerRepository borrowerRepository;
    
    @Autowired
    private BorrowRecordRepository borrowRecordRepository;

    // Borrower methods
    public Borrower registerBorrower(Borrower borrower) {
        if (borrowerRepository.existsByEmail(borrower.getEmail())) {
            throw new IllegalArgumentException("Borrower with this email already exists");
        }
        return borrowerRepository.save(borrower);
    }

    public List<Borrower> getAllBorrowers() {
        return borrowerRepository.findAll();
    }

    public Optional<Borrower> getBorrowerById(Long id) {
        return borrowerRepository.findById(id);
    }

    // Book methods
    public Book registerBook(Book book) {
        return bookRepository.save(book);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableTrue();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // Borrow/Return methods
    @Transactional
    public BorrowRecord borrowBook(Long bookId, Long borrowerId) {
        // Check if book exists and is available
        Book book = bookRepository.findByIdAndAvailableTrue(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found or not available"));
        
        // Check if borrower exists
        Borrower borrower = borrowerRepository.findById(borrowerId)
                .orElseThrow(() -> new IllegalArgumentException("Borrower not found"));
        
        // Check if book is already borrowed by someone else
        if (borrowRecordRepository.existsByBookIdAndReturnDateIsNull(bookId)) {
            throw new IllegalStateException("Book is already borrowed by another user");
        }
        
        // Create borrow record
        BorrowRecord borrowRecord = new BorrowRecord(borrower, book);
        borrowRecord = borrowRecordRepository.save(borrowRecord);
        
        // Mark book as unavailable
        book.setAvailable(false);
        bookRepository.save(book);
        
        return borrowRecord;
    }

    @Transactional
    public BorrowRecord returnBook(Long bookId) {
        // Find active borrow record for this book
        BorrowRecord borrowRecord = borrowRecordRepository.findByBookIdAndReturnDateIsNull(bookId)
                .orElseThrow(() -> new IllegalArgumentException("No active borrow record found for this book"));
        
        // Set return date
        borrowRecord.setReturnDate(java.time.LocalDate.now());
        borrowRecordRepository.save(borrowRecord);
        
        // Mark book as available
        Book book = borrowRecord.getBook();
        book.setAvailable(true);
        bookRepository.save(book);
        
        return borrowRecord;
    }
}
