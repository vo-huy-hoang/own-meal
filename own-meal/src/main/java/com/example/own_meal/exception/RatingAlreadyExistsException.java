package com.example.own_meal.exception;

public class RatingAlreadyExistsException extends RuntimeException{
    public RatingAlreadyExistsException(String message) {
        super(message);
    }
}
