package com.reactive.book_service.Exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
    super(message);
    }
}
