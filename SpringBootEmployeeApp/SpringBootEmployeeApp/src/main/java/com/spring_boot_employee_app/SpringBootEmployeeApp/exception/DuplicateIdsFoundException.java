package com.spring_boot_employee_app.SpringBootEmployeeApp.exception;

public class DuplicateIdsFoundException extends RuntimeException{

    public DuplicateIdsFoundException(String message) {
        super(message);
    }
}
