package com.proj.roomservice.exception;

public class NoSuchRoomException extends RuntimeException {
    public NoSuchRoomException(String message) {
        super(message);
    }
}
