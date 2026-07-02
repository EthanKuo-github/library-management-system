package library.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BookResponse {
    private String isbn;
    private String name;
    private String author;
    private String introduction;
    private boolean available;
}