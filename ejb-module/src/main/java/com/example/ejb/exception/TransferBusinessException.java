package com.example.ejb.exception;

public class TransferBusinessException extends RuntimeException {

    public TransferBusinessException(String message) {
        super(message);
    }
}
