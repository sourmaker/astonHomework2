package ru.aston.hometask;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

@Getter
@NoArgsConstructor
@EqualsAndHashCode
public class Book implements Serializable {
    private String bookTitle;
    private int pages;
    private int publicationYear;

    public Book(String bookTitle, int pageCount, int publicationYear) {
        this.bookTitle = bookTitle;
        this.pages = pageCount;
        this.publicationYear = publicationYear;
    }

    @Override
    public String toString() {
        return
                "bookTitle='" + bookTitle + '\'' +
                ", pageCount=" + pages +
                ", publicationYear=" + publicationYear +
                '}';
    }

}
