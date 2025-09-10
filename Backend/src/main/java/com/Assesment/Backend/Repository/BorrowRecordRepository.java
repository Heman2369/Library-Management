package com.Assesment.Backend.Repository;

import com.Assesment.Backend.DataModels.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    Optional<BorrowRecord> findByBookIdAndReturnDateIsNull(Long bookId);
    
    @Query("SELECT br FROM BorrowRecord br WHERE br.book.id = :bookId AND br.borrower.id = :borrowerId AND br.returnDate IS NULL")
    Optional<BorrowRecord> findActiveBorrow(@Param("bookId") Long bookId, @Param("borrowerId") Long borrowerId);
    
    boolean existsByBookIdAndReturnDateIsNull(Long bookId);
}