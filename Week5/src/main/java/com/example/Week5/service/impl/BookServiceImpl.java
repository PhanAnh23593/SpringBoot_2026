package com.example.Week5.service.impl;

import com.example.Week5.dto.request.CreateBookRequest;
import com.example.Week5.dto.response.BookResponse;
import com.example.Week5.model.Author;
import com.example.Week5.model.Book;
import com.example.Week5.enums.BookCategory;
import com.example.Week5.enums.BookStatus;
import com.example.Week5.exception.AppException;
import com.example.Week5.repository.AuthorRepository;
import com.example.Week5.repository.BookRepository;
import com.example.Week5.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Override
    public BookResponse create(CreateBookRequest request) {
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new AppException("Không tìm thấy tác giả với ID: " + request.getAuthorId(),HttpStatus.NOT_FOUND));
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new AppException( "Mã ISBN đã tồn tại trong hệ thống",HttpStatus.CONFLICT);
        }

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setCategory(request.getCategory());
        book.setPublishedyear(request.getPublishedyear());
        book.setTotalcopies(request.getTotalcopies());
        book.setAvailablecopies(request.getTotalcopies());
        book.setStatus(BookStatus.AVAILABLE);
        book.setAuthor(author);

        return mapToResponse(bookRepository.save(book));
    }

    @Override
    public BookResponse borrowBook(Long id) {
        Book book = getBookById(id);

        if (book.getStatus() == BookStatus.DISCONTINUED) {
            throw new AppException("Sách đã ngừng lưu hành",HttpStatus.BAD_REQUEST);
        }
        if (book.getAvailablecopies() == 0) {
            throw new AppException("Sách hiện tại đã hết",HttpStatus.BAD_REQUEST);
        }
        book.setAvailablecopies(book.getAvailablecopies() - 1);
        if (book.getAvailablecopies() == 0) {
            book.setStatus(BookStatus.OUT_OF_STOCK);
        }

        return mapToResponse(bookRepository.save(book));
    }

    @Override
    public BookResponse returnBook(Long id) {
        Book book = getBookById(id);

        if (book.getAvailablecopies().equals(book.getAvailablecopies())) {
            throw new AppException( "Sách đã đủ, không thể trả thêm",HttpStatus.BAD_REQUEST);
        }
        book.setAvailablecopies(book.getAvailablecopies() + 1);
        if (book.getStatus() == BookStatus.OUT_OF_STOCK) {
            book.setStatus(BookStatus.AVAILABLE);
        }

        return mapToResponse(bookRepository.save(book));
    }

    @Override
    public void delete(Long id) {
        Book book = getBookById(id);
        if (book.getAvailablecopies() < book.getTotalcopies()) {
            throw new AppException( "Không thể xóa, sách đang có người mượn",HttpStatus.BAD_REQUEST);
        }

        bookRepository.delete(book);
    }

    @Override
    public Page<BookResponse> findAll(Pageable pageable) {
        return bookRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public Page<BookResponse> search(String keyword, Pageable pageable) {
        return bookRepository.findByTitleContainingIgnoreCase(keyword, pageable).map(this::mapToResponse);
    }

    @Override
    public Page<BookResponse> findByCategory(BookCategory category, Pageable pageable) {
        return bookRepository.findByCategory(category, pageable).map(this::mapToResponse);
    }

    @Override
    public Page<BookResponse> findBooksByAuthor(Long authorId, Pageable pageable) {
        if (!authorRepository.existsById(authorId)) {
            throw new AppException("Không tìm thấy tác giả",HttpStatus.NOT_FOUND);
        }
        return bookRepository.findByAuthorId(authorId, pageable).map(this::mapToResponse);
    }

    @Override
    public BookResponse findById(Long id) {
        return mapToResponse(getBookById(id));
    }

    @Override
    public BookResponse update(Long id, CreateBookRequest request) {
        Book book = getBookById(id);

        if (!book.getIsbn().equals(request.getIsbn()) && bookRepository.existsByIsbn(request.getIsbn())) {
            throw new AppException("Mã ISBN đã tồn tại trong hệ thống",HttpStatus.CONFLICT);
        }

        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setCategory(request.getCategory());
        book.setPublishedyear(request.getPublishedyear());

        int diff = request.getTotalcopies() - book.getTotalcopies();
        book.setTotalcopies(request.getTotalcopies());
        book.setAvailablecopies(book.getAvailablecopies() + diff);
        if (book.getAvailablecopies() > 0 && book.getStatus() == BookStatus.OUT_OF_STOCK) {
            book.setStatus(BookStatus.AVAILABLE);
        } else if (book.getAvailablecopies() <= 0) {
            book.setAvailablecopies(0);
            book.setStatus(BookStatus.OUT_OF_STOCK);
        }

        return mapToResponse(bookRepository.save(book));
    }

    private Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new AppException( "Không tìm thấy sách với ID: " + id,HttpStatus.NOT_FOUND));
    }
    private BookResponse mapToResponse(Book book) {
        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .isbn(book.getIsbn())
                .category(book.getCategory().name())
                .status(book.getStatus().name())
                .totalCopies(book.getTotalcopies())
                .availableCopies(book.getAvailablecopies())
                .publishedYear(book.getPublishedyear())
                .authorId(book.getAuthor().getId())
                .authorName(book.getAuthor().getName())
                .build();
    }
}