package com.rh_management.contract.controller;

import com.rh_management.contract.entity.Employee;
import com.rh_management.contract.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    // Get employee by num (with contracts)
    @GetMapping("/num/{num}")
    public ResponseEntity<Employee> getEmployeeByNum(@PathVariable String num) {
        Optional<Employee> employee = employeeService.getEmployeeByNum(num);
        return employee.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Check if employee exists by num
    @GetMapping("/num/{num}/exists")
    public ResponseEntity<Boolean> employeeExists(@PathVariable String num) {
        boolean exists = employeeService.employeeExists(num);
        return ResponseEntity.ok(exists);
    }
}