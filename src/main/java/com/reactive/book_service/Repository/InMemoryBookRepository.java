package com.reactive.book_service.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import com.reactive.book_service.Model.Book;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class InMemoryBookRepository implements BookRepository {

    private final Map<String, Book> store = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);


    public InMemoryBookRepository() {
    // seed with a couple of books
    Book b1 = new Book(String.valueOf(idGenerator.getAndIncrement()), "Reactive Spring", "Josh Long", "ISBN-REACT-001", java.time.LocalDate.of(2020,1,1));
    Book b2 = new Book(String.valueOf(idGenerator.getAndIncrement()), "Spring in Action", "Craig Walls", "ISBN-SP-002", java.time.LocalDate.of(2018,5,10));
    store.put(b1.getId(), b1);
    store.put(b2.getId(), b2);
    }

    @Override
    public Flux<Book> findAll() {
    return Flux.fromIterable(store.values());
    }


    @Override
    public Mono<Book> findById(String id) {
    Book b = store.get(id);
    return b == null ? Mono.empty() : Mono.just(b);
    }


    @Override
    public Mono<Book> save(Book book) {
    String id = String.valueOf(idGenerator.getAndIncrement());
    book.setId(id);
    store.put(id, book);
    return Mono.just(book);
    }


    @Override
    public Mono<Book> update(String id, Book book) {
    return Mono.defer(() -> {
    Book existing = store.get(id);
    if (existing == null) return Mono.empty();
    // Only update allowed fields (keep id)
    existing.setTitle(book.getTitle());
    existing.setAuthor(book.getAuthor());
    existing.setIsbn(book.getIsbn());
    existing.setPublishedDate(book.getPublishedDate());
    store.put(id, existing);
    return Mono.just(existing);
    });
    }


    @Override
    public Mono<Void> deleteById(String id) {
    store.remove(id);
    return Mono.empty();
    }

}
