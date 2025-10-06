package com.rh_management.contract.service;

import com.rh_management.contract.entity.Employee;
import com.rh_management.contract.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAllWithContracts();
    }

    public Optional<Employee> getEmployeeByNum(String num) {
        return employeeRepository.findByNumWithContracts(num);
    }

    public boolean employeeExists(String num) {
        return employeeRepository.existsByNum(num);
    }
}