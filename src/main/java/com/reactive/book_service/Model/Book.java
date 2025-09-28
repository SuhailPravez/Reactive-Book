package com.reactive.book_service.Model;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Book {

private String id;


@NotBlank(message = "title is required")
private String title;


@NotBlank(message = "author is required")
private String author;


private String isbn;


@NotNull(message = "publishedDate is required")
private LocalDate publishedDate;


public Book() {}


public Book(String id, String title, String author, String isbn, LocalDate publishedDate) {
this.id = id;
this.title = title;
this.author = author;
this.isbn = isbn;
this.publishedDate = publishedDate;
}
public String getId() {
return id;
}


public void setId(String id) {
this.id = id;
}


public String getTitle() {
return title;
}


public void setTitle(String title) {
this.title = title;
}


public String getAuthor() {
return author;
}


public void setAuthor(String author) {
this.author = author;
}


public String getIsbn() {
return isbn;
}


public void setIsbn(String isbn) {
this.isbn = isbn;
}


public LocalDate getPublishedDate() {
return publishedDate;
}


public void setPublishedDate(LocalDate publishedDate) {
this.publishedDate = publishedDate;
}


@Override
public boolean equals(Object o) {
if (this == o) return true;
if (o == null || getClass() != o.getClass()) return false;
Book book = (Book) o;
return Objects.equals(id, book.id);
}


@Override
public int hashCode() {
return Objects.hash(id);
}
}
