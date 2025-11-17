package com.spring_boot_employee_app.SpringBootEmployeeApp.repository;

import com.spring_boot_employee_app.SpringBootEmployeeApp.entity.Employee;
import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
