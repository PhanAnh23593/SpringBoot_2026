package com.example.Week5.dto.response;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class BookResponse {
    private Long id;
    private String title;
    private String isbn;
    private String category;
    private String status;
    private Integer totalCopies;
    private Integer availableCopies;
    private Integer publishedYear;
    private Long authorId;
    private String authorName;
}
