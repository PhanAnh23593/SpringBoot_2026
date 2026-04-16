package com.example.Week5.repository;

import com.example.Week5.enums.BookCategory;
import com.example.Week5.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

    boolean existsByIsbn(String isbn);


    Page<Book> findByAuthorId(Long authorId, Pageable pageable);


    Page<Book> findByTitleContainingIgnoreCase(String keyword, Pageable pageable);


    Page<Book> findByCategory(BookCategory category, Pageable pageable);
}
