package com.reactive.book_service.Service;

import org.springframework.stereotype.Service;

import com.reactive.book_service.Exceptions.NotFoundException;
import com.reactive.book_service.Model.Book;
import com.reactive.book_service.Repository.BookRepository;
import com.reactive.book_service.Repository.InMemoryBookRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class BookService {
private final BookRepository repository;


public BookService() {
// using our in-memory implementation; replace with real reactive repository when needed
this.repository = new InMemoryBookRepository();
}


public Flux<Book> getAll() {
return repository.findAll();
}


public Mono<Book> getById(String id) {
return repository.findById(id).switchIfEmpty(Mono.error(new NotFoundException("Book not found with id: " + id)));
}


public Mono<Book> create(Book book) {
return repository.save(book);
}


public Mono<Book> update(String id, Book book) {
return repository.update(id, book).switchIfEmpty(Mono.error(new NotFoundException("Book not found with id: " + id)));
}


public Mono<Void> delete(String id) {
return repository.findById(id)
.switchIfEmpty(Mono.error(new NotFoundException("Book not found with id: " + id)))
.flatMap(b -> repository.deleteById(id));
}
}
