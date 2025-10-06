package com.rh_management.contract.repository;

import com.rh_management.contract.entity.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {

    @Query("SELECT c FROM Contract c WHERE c.dateFinContrat BETWEEN :startDate AND :endDate")
    List<Contract> findContractsEndingBetween(@Param("startDate") LocalDate startDate,
                                              @Param("endDate") LocalDate endDate);

    @Query("SELECT c FROM Contract c JOIN FETCH c.employee WHERE c.dateFinContrat BETWEEN :startDate AND :endDate")
    List<Contract> findContractsEndingBetweenWithEmployee(@Param("startDate") LocalDate startDate,
                                                          @Param("endDate") LocalDate endDate);
}