package library.service.impl;

import library.dto.BookResponse;
import library.repository.BookRepository;
import library.repository.InventoryRepository;
import library.service.BookService;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final InventoryRepository inventoryRepository;

    public BookServiceImpl(BookRepository bookRepository, InventoryRepository inventoryRepository) {
        this.bookRepository = bookRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public List<BookResponse> listAllBooks() {

        Set<String> availableIsbns = new HashSet<>(
                inventoryRepository.findDistinctIsbnsByStatus("在庫")
        );

        return bookRepository.findAll().stream()
                .map(book -> new BookResponse(
                        book.getIsbn(),
                        book.getName(),
                        book.getAuthor(),
                        book.getIntroduction(),
                        availableIsbns.contains(book.getIsbn())
                ))
                .collect(Collectors.toList());
    }
}