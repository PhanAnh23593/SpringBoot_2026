package com.example.Week5.dto.request;

import com.example.Week5.enums.BookCategory;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateBookRequest {

    @NotBlank(message = "Tiêu đề không được để trống")
    @Size(min = 2, max = 200 ,message = "Tiêu đề phải nằm trong khoảng từ 2 -> 200 ký tự")
    private String title;


    @NotBlank(message = "ISBN Không được để trống")
    private String isbn;


    @NotNull(message = "Thể loại không được để trống ")
    private BookCategory category;


    @NotNull(message = "Số lượng dang sách không được để trống")
    @Min(value = 1, message = "Số lượng danh sách tối thiểu là 1")
    private Integer totalcopies;



    private  Integer publishedyear;


    @NotNull(message = "ID tác giả không được để trống")
    private Long authorId;

}
