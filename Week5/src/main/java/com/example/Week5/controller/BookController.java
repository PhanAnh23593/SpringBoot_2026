package com.example.Week5.controller;

import com.example.Week5.dto.request.CreateBookRequest;
import com.example.Week5.dto.response.ApiResponse;
import com.example.Week5.dto.response.BookResponse;
import com.example.Week5.enums.BookCategory;
import com.example.Week5.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    @PostMapping
    public ResponseEntity<ApiResponse<BookResponse>> createBook(@Valid @RequestBody CreateBookRequest request) {
        BookResponse bookData = bookService.create(request);
        ApiResponse<BookResponse> response = ApiResponse.<BookResponse>builder()
                .status(HttpStatus.CREATED.value())
                .message("Thêm sách mới thành công")
                .data(bookData)
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping
    public ResponseEntity<ApiResponse<Page<BookResponse>>> getAllBooks(Pageable pageable) {
        Page<BookResponse> pageData = bookService.findAll(pageable);
        ApiResponse<Page<BookResponse>> response = ApiResponse.<Page<BookResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh sách sách thành công")
                .data(pageData)
                .build();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponse>> getBookById(@PathVariable Long id) {
        BookResponse bookData = bookService.findById(id);
        ApiResponse<BookResponse> response = ApiResponse.<BookResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy thông tin sách thành công")
                .data(bookData)
                .build();
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookResponse>> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody CreateBookRequest request) {
        BookResponse bookData = bookService.update(id, request);
        ApiResponse<BookResponse> response = ApiResponse.<BookResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Cập nhật thông tin sách thành công")
                .data(bookData)
                .build();
        return ResponseEntity.ok(response);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(HttpStatus.OK.value())
                .message("Xóa sách thành công")
                .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/borrow")
    public ResponseEntity<ApiResponse<BookResponse>> borrowBook(@PathVariable Long id) {
        BookResponse bookData = bookService.borrowBook(id);
        ApiResponse<BookResponse> response = ApiResponse.<BookResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Mượn sách thành công")
                .data(bookData)
                .build();
        return ResponseEntity.ok(response);
    }


    @PostMapping("/{id}/return")
    public ResponseEntity<ApiResponse<BookResponse>> returnBook(@PathVariable Long id) {
        BookResponse bookData = bookService.returnBook(id);
        ApiResponse<BookResponse> response = ApiResponse.<BookResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Trả sách thành công")
                .data(bookData)
                .build();
        return ResponseEntity.ok(response);
    }


    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<BookResponse>>> searchBooks(
            @RequestParam String keyword,
            Pageable pageable) {
        Page<BookResponse> pageData = bookService.search(keyword, pageable);
        ApiResponse<Page<BookResponse>> response = ApiResponse.<Page<BookResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Tìm kiếm sách thành công")
                .data(pageData)
                .build();
        return ResponseEntity.ok(response);
    }


    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<Page<BookResponse>>> getBooksByCategory(
            @PathVariable BookCategory category,
            Pageable pageable) {
        Page<BookResponse> pageData = bookService.findByCategory(category, pageable);
        ApiResponse<Page<BookResponse>> response = ApiResponse.<Page<BookResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lọc sách theo thể loại thành công")
                .data(pageData)
                .build();
        return ResponseEntity.ok(response);
    }
}