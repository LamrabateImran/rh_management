package com.rh_management.contract.service;

import com.rh_management.contract.entity.Contract;
import com.rh_management.contract.repository.ContractRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AlertService {

    private final ContractRepository contractRepository;

    public List<Contract> getContractsEndingSoon() {
        // LocalDate today = LocalDate.now();S
        LocalDate today = LocalDate.of(2022, 12, 1);
        LocalDate endDate = today.plusDays(15);

        return contractRepository.findContractsEndingBetweenWithEmployee(today, endDate);
    }
}