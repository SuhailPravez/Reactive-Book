package com.reactive.book_service.Repository;

import com.reactive.book_service.Model.Book;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BookRepository {
    Flux<Book> findAll();
    Mono<Book> findById(String id);
    Mono<Book> save(Book book);
    Mono<Book> update(String id, Book book);
    Mono<Void> deleteById(String id);

}
