package com.example.Week5.service;

import com.example.Week5.dto.response.BookResponse;
import com.example.Week5.dto.request.CreateBookRequest;
import com.example.Week5.enums.BookCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BookService {
    BookResponse create(CreateBookRequest request);
    BookResponse update(Long id, CreateBookRequest request);
    void delete(Long id);
    BookResponse findById(Long id);

    // Các hàm có sử dụng Pageable
    Page<BookResponse> findAll(Pageable pageable);
    Page<BookResponse> search(String keyword, Pageable pageable);
    Page<BookResponse> findByCategory(BookCategory category, Pageable pageable);
    Page<BookResponse> findBooksByAuthor(Long authorId, Pageable pageable);

    // Nghiệp vụ mượn - trả
    BookResponse borrowBook(Long id);
    BookResponse returnBook(Long id);
}