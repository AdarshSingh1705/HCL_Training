package com.adarsh.exception;

public class StudentNotFoundException extends RuntimeException{

    public StudentNotFoundException(int id) {
        super("Student ID " + id + " not found");
    }
}
