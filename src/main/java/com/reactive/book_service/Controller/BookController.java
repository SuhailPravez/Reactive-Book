package com.reactive.book_service.Controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reactive.book_service.Model.Book;
import com.reactive.book_service.Service.BookService;

import jakarta.validation.Valid;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/books")
public class BookController {
private final BookService bookService;


public BookController(BookService bookService) {
this.bookService = bookService;
}


@GetMapping(produces = MediaType.APPLICATION_NDJSON_VALUE)
public Flux<Book> getAll() {
return bookService.getAll();
}


@GetMapping("/{id}")
public Mono<ResponseEntity<Book>> getById(@PathVariable String id) {
return bookService.getById(id)
.map(ResponseEntity::ok);
}


@PostMapping
public Mono<ResponseEntity<Book>> create(@Valid @RequestBody Book book) {
return bookService.create(book)
.map(b -> ResponseEntity.status(201).body(b));
}


@PutMapping("/{id}")
public Mono<ResponseEntity<Book>> update(@PathVariable String id, @Valid @RequestBody Book book) {
return bookService.update(id, book)
.map(ResponseEntity::ok);
}


@DeleteMapping("/{id}")
public Mono<ResponseEntity<Void>> delete(@PathVariable String id) {
return bookService.delete(id)
.then(Mono.just(ResponseEntity.noContent().<Void>build()));
}
}
