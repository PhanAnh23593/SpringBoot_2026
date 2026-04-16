package com.example.Week5.service;

import com.example.Week5.dto.response.AuthorResponse;
import com.example.Week5.dto.request.CreateAuthorRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AuthorService {
    AuthorResponse create(CreateAuthorRequest request);
    Page<AuthorResponse> findAll(Pageable pageable);
    AuthorResponse findByid(Long id);
    AuthorResponse update(Long id,CreateAuthorRequest request);
    void delete(Long id);

}
