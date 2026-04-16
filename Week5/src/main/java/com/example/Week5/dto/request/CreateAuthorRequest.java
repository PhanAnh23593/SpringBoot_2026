package com.example.Week5.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateAuthorRequest {

    @NotBlank(message = "Tên Không để trống")
    @Size(min = 2, max = 100,message = "Tên phải nằm trong khoảng từ 2 đếm 100 ký tự")
    private String name;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng đính dạng")
    private String email;

    @Size(min = 10, max = 10,message = "SĐT phải có 10 số")
    private String phone;
}
