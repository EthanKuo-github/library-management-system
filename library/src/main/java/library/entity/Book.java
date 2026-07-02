package library.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "book")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @Column(name = "isbn", length = 20)
    private String isbn;

    @Column(name = "name", nullable = false, length = 200)
    private String name;

    @Column(name = "author", nullable = false, length = 100)
    private String author;

    @Column(name = "introduction", columnDefinition = "TEXT")
    private String introduction;
}