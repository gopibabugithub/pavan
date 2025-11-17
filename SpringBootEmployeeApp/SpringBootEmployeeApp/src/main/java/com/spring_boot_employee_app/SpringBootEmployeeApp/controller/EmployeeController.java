package com.spring_boot_employee_app.SpringBootEmployeeApp.controller;

import com.spring_boot_employee_app.SpringBootEmployeeApp.entity.Employee;
import com.spring_boot_employee_app.SpringBootEmployeeApp.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);


    @Autowired
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    // http://localhost:8080/employees
    @PostMapping("/employees")
    public Employee saveEmployee(@RequestBody Employee employee) {
        logger.info("Request to save employee: {}",employee);
        Employee savedEmp = employeeService.saveEmployee(employee);
        logger.info("Employee saved successfully with ID: {}",savedEmp.getId());
        return employeeService.saveEmployee(employee);
    }


    // http://localhost:8080/id
    // http://localhost:8080/10
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Long id) {
        logger.info("Request received to fetch employee with ID: {}", id);
        Employee emp = employeeService.getEmployeeById(id);
        logger.info("Employee fetched successfully: {}", emp);
        return ResponseEntity.ok(emp);
    }

}
