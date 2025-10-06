package com.rh_management.contract.repository;

import com.rh_management.contract.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT e FROM Employee e LEFT JOIN FETCH e.contracts")
    List<Employee> findAllWithContracts();

    // Find by num with contracts
    @Query("SELECT e FROM Employee e LEFT JOIN FETCH e.contracts WHERE e.num = :num")
    Optional<Employee> findByNumWithContracts(@Param("num") String num);

    // Check if num exists
    boolean existsByNum(String num);
}