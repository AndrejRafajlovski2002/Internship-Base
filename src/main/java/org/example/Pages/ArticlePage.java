package org.example.Pages;

import lombok.Getter;
import org.example.Model.Page;

import java.time.LocalDate;
import java.util.Objects;

@Getter
public class ArticlePage extends Page {

    private final String author;
    private final LocalDate publishedDate;

    public ArticlePage(String name, String author, LocalDate publishedDate) {
        super(name);
        Objects.requireNonNull(author, "author");
        String a = author.strip();
        if (a.isEmpty()) {
            throw new IllegalArgumentException("author must not be blank");
        }
        this.author = a;
        this.publishedDate = Objects.requireNonNull(publishedDate, "publishedDate");
    }
}
