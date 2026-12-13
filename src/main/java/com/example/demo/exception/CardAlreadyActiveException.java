package com.example.demo.exception;

public class CardAlreadyActiveException extends RuntimeException {

    public CardAlreadyActiveException(String message) {
        super(message);
    }
}