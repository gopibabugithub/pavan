package com.spring_boot_employee_app.SpringBootEmployeeApp.service;

import com.spring_boot_employee_app.SpringBootEmployeeApp.entity.Employee;
import com.spring_boot_employee_app.SpringBootEmployeeApp.exception.DuplicateIdsFoundException;
import com.spring_boot_employee_app.SpringBootEmployeeApp.exception.EmpIdNotFoundException;
import com.spring_boot_employee_app.SpringBootEmployeeApp.repository.EmployeeRepository;
import com.spring_boot_employee_app.SpringBootEmployeeApp.validator.EmployeeValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);


    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    EmployeeValidator validator;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    public Employee saveEmployee(Employee employee) {
        logger.debug("Validating employee before save: {}", employee);
        EmployeeValidator.validate(employee);
        Employee savedEmp = employeeRepository.save(employee);
        logger.debug("Employee saved: {}", savedEmp);
        return savedEmp;
    }

    public Employee getEmployeeById(Long id) {
        logger.info("Fetching employee with ID: {}", id);

        List<Employee> employees = employeeRepository.findAll()
                .stream()
                .filter(emp -> emp.getId().equals(id))
                .toList();

        if (employees.isEmpty()) {
            logger.error("Employee ID not found: {}", id);
            throw new EmpIdNotFoundException("Employee ID not found: " + id);
        }

        if (employees.size() > 1) {
            logger.error("Duplicate employees found with ID: {}", id);
            throw new RuntimeException("Duplicate IDs found for employee ID: " + id);
        }

        logger.info("Employee fetched successfully: {}", employees.get(0));
        return employees.get(0);
    }
}

//    // ✅ Fetch only employee based on ID
//    public Employee getEmployeeById(Long id) {
//        // Using findById() -> returns Optional<Employee>
//        return employeeRepository.findById(id)
//                .orElseThrow(() -> new EmpIdNotFoundException("Employee ID not found: " + id));
//    }
//}

