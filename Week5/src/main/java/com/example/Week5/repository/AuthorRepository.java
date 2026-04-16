package com.example.Week5.repository;

import com.example.Week5.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author,Long> {
    boolean existsByEmail(String email);

}
