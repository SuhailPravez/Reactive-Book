package com.reactive.book_service.Handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ServerWebExchange;

import com.reactive.book_service.Exceptions.NotFoundException;

import reactor.core.publisher.Mono;

@ControllerAdvice
public class GlobalErrorHandler {


@ExceptionHandler(NotFoundException.class)
public Mono<Void> handleNotFound(ServerWebExchange exchange, NotFoundException ex) {
exchange.getResponse().setStatusCode(HttpStatus.NOT_FOUND);
exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);
String body = String.format("{\"error\": \"%s\"}", ex.getMessage());
byte[] bytes = body.getBytes();
return exchange.getResponse().writeWith(Mono.just(exchange.getResponse().bufferFactory().wrap(bytes)));
}
}
