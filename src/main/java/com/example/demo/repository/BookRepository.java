package com.example.demo.repository;

import com.example.demo.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("select b from Book b where b.published = true and b.price < :maxPrice")
    List<Book> findAffordablePublishedBooks(double maxPrice);

    Page<Book> findByAuthorContainingIgnoreCase(String author, Pageable pageable);
}