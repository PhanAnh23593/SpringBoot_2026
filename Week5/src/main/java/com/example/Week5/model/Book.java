package com.example.Week5.model;


import com.example.Week5.enums.BookCategory;
import com.example.Week5.enums.BookStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "books")
public class Book {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 200)
    private String title;

    @Column(unique = true,nullable = false)
    private String isbn;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookCategory category;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookStatus status = BookStatus.AVAILABLE;


    @Column(nullable = false)
    private Integer totalcopies;

    @Column(nullable = false)
    private Integer availablecopies;


    private  Integer publishedyear;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id",nullable = false)
    private Author author;

    @CreationTimestamp
    @Column(name = "create_at",updatable = false)
    private LocalDateTime createdAt;


    @UpdateTimestamp
    @Column(name = "update_at")
    private LocalDateTime updateAt;




}
