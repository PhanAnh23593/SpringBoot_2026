package com.example.Week5.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@Builder
public class AuthorResponse {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private LocalDateTime createAt;
}
