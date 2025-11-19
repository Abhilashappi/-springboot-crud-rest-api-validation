package net.alanbinu.springboot.springbootcrudrestapivalidation.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
