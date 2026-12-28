package com.lovepreet.hospital.exception;

public class DuplicateBookingException extends RuntimeException {
    public DuplicateBookingException(String message) { super(message); }
}
