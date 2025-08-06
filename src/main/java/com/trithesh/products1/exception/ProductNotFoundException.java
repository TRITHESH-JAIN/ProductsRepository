package com.trithesh.products1.exception;

public class ProductNotFoundException extends Exception {
    public ProductNotFoundException() {

    }

    public ProductNotFoundException(String message) {
        super(message);
    }
}
