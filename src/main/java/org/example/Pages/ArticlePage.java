package org.example.Pages;

import lombok.Getter;
import org.example.Model.Page;

import java.time.LocalDate;


@Getter
public class ArticlePage extends Page {

    private final String author;
    private final LocalDate publishedDate;

    public ArticlePage(String name, String author, LocalDate publishedDate) {
        super(name);
        validateFields(author, publishedDate);
        this.author = author;
        this.publishedDate = publishedDate;
    }

    private void validateFields(String author, LocalDate publishedDate) {

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author must not be null or blank");
        }

        if (publishedDate == null) {
            throw new IllegalArgumentException("Published date must not be null");
        }
    }

}