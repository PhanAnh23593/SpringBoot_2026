package com.example.Week5.service.impl;


import com.example.Week5.dto.response.AuthorResponse;
import com.example.Week5.dto.request.CreateAuthorRequest;
import com.example.Week5.exception.AppException;
import com.example.Week5.model.Author;
import com.example.Week5.repository.AuthorRepository;
import com.example.Week5.service.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;


    private AuthorResponse mapToResponse(Author author) {
        return AuthorResponse.builder()
                .id(author.getId())
                .name(author.getName())
                .email(author.getEmail())
                .phone(author.getPhone())
                .createAt(author.getCreatedAt())
                .build();
    }

    @Override
    public AuthorResponse create(CreateAuthorRequest request){
        if(authorRepository.existsByEmail(request.getEmail())){
            throw new AppException("Email đã tồn tại trong hệ thống ",HttpStatus.CONFLICT);
        }

        Author author = new Author();
        author.setName(request.getName());
        author.setEmail(request.getEmail());
        author.setPhone((request.getPhone()));

        Author savedAuthor = authorRepository.save(author);
        return mapToResponse(savedAuthor);
    }

    @Override
    public Page<AuthorResponse> findAll(Pageable pageable){
        return authorRepository.findAll(pageable).map(this::mapToResponse);
    }

    private Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new AppException( "Không tìm thấy tác giả với ID: " + id,HttpStatus.NOT_FOUND));
    }

    @Override
    public AuthorResponse findByid(Long id){
        Author author = getAuthorById(id);
        return mapToResponse(author);
    }

    @Override
    public AuthorResponse update(Long id,CreateAuthorRequest request){
        Author author = getAuthorById(id);
        if (!author.getEmail().equals(request.getEmail()) && authorRepository.existsByEmail(request.getEmail())){
            throw new AppException("Email đã tồn tại",HttpStatus.CONFLICT);
        }
        author.setPhone(request.getPhone());
        author.setName(request.getName());
        author.setEmail(request.getEmail());

        return mapToResponse(author);
    }
    public void delete(Long id){
        Author author = getAuthorById(id);
        if(!author.getBooks().isEmpty()){
            throw new AppException("Vẫm còn sách trong hệ thống không thể xóa tác giả",HttpStatus.BAD_REQUEST);
        }

        authorRepository.delete(author);
    }

}
