package com.example.Week5.controller;

import com.example.Week5.dto.request.CreateAuthorRequest;
import com.example.Week5.dto.response.ApiResponse;
import com.example.Week5.dto.response.AuthorResponse;
import com.example.Week5.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<ApiResponse<AuthorResponse>> createAuthor(@Valid @RequestBody CreateAuthorRequest request) {
        AuthorResponse authorData = authorService.create(request);

        ApiResponse<AuthorResponse> response = ApiResponse.<AuthorResponse>builder()
                .status(HttpStatus.CREATED.value())
                .message("Tạo tác giả thành công")
                .data(authorData)
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<AuthorResponse>>> getAllAuthors(Pageable pageable) {
        Page<AuthorResponse> pageData = authorService.findAll(pageable);

        ApiResponse<Page<AuthorResponse>> response = ApiResponse.<Page<AuthorResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh sách tác giả thành công")
                .data(pageData)
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AuthorResponse>> getAuthorById(@PathVariable Long id) {
        AuthorResponse authorData = authorService.findByid(id);

        ApiResponse<AuthorResponse> response = ApiResponse.<AuthorResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy thông tin tác giả thành công")
                .data(authorData)
                .build();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AuthorResponse>> updateAuthor(
            @PathVariable Long id,
            @Valid @RequestBody CreateAuthorRequest request) {
        AuthorResponse authorData = authorService.update(id, request);

        ApiResponse<AuthorResponse> response = ApiResponse.<AuthorResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Cập nhật tác giả thành công")
                .data(authorData)
                .build();

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAuthor(@PathVariable Long id) {
        authorService.delete(id);
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(HttpStatus.OK.value())
                .message("Xóa tác giả thành công")
                .build();

        return ResponseEntity.ok(response);
    }
}