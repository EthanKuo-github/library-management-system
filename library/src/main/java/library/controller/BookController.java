package library.controller;

import library.dto.BookResponse;
import library.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 *書籍查詢API
 *瀏覽書籍不需要登入
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     *取得所有書籍列表
     */
    @GetMapping
    public ResponseEntity<List<BookResponse>> listAllBooks() {
        return ResponseEntity.ok(bookService.listAllBooks());
    }
}