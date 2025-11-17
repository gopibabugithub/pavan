package com.spring_boot_employee_app.SpringBootEmployeeApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeAppController {

    @GetMapping("/name")
    public String getName(){

        return "Hello Spring boot";
    }
}
