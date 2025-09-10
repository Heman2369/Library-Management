package com.Assesment.Backend.Repository;

import com.Assesment.Backend.DataModels.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAvailableTrue();
    Optional<Book> findByIdAndAvailableTrue(Long id);
    boolean existsByIsbn(String isbn);
    
    @Query("SELECT COUNT(b) > 0 FROM Book b WHERE b.isbn = :isbn AND b.title = :title AND b.author = :author")
    boolean existsByIsbnTitleAuthor(@Param("isbn") String isbn, 
                                   @Param("title") String title, 
                                   @Param("author") String author);
}
