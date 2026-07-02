package library.service;

import library.dto.BookResponse;

import java.util.List;

public interface BookService {
    List<BookResponse> listAllBooks();
}