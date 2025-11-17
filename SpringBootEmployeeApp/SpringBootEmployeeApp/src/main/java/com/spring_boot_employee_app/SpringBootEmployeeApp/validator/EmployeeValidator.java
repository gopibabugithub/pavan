package com.spring_boot_employee_app.SpringBootEmployeeApp.validator;

import com.spring_boot_employee_app.SpringBootEmployeeApp.entity.Employee;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

@Component
public class EmployeeValidator {

    public static void validate(Employee emp) {
        if (emp.getName() == null || emp.getName().trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Name is required");
        }

        if (emp.getAge() == null || emp.getAge() < 5) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Age must be 5 or above");
      }
        if (emp.getEmail() == null || !emp.getEmail().endsWith(".com")) {
            throw new ResponseStatusException( HttpStatus.BAD_REQUEST, "Email must end with .com");
        }
    }
}
