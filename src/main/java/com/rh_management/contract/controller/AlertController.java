package com.rh_management.contract.controller;

import com.rh_management.contract.entity.Contract;
import com.rh_management.contract.service.AlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class AlertController {

    private final AlertService alertService;

    @GetMapping("/contracts-ending-soon")
    public ResponseEntity<List<Map<String, Object>>> getContractsEndingSoon() {
        List<Contract> contracts = alertService.getContractsEndingSoon();

        List<Map<String, Object>> alertData = contracts.stream()
                .map(contract -> {
                    Map<String, Object> alert = new HashMap<>();
                    alert.put("contractId", contract.getContractId());
                    alert.put("employeeId", contract.getEmployee().getEmployeeId());
                    alert.put("employeeNum", contract.getEmployee().getNum()); // Added num field
                    alert.put("employeeName", contract.getEmployee().getNom() + " " + contract.getEmployee().getPrenom());
                    alert.put("employeeMatricule", contract.getEmployee().getRefMatricule());
                    alert.put("poste", contract.getPoste());
                    alert.put("departement", contract.getDepartement());
                    alert.put("dateFinContrat", contract.getDateFinContrat());
                    alert.put("daysLeft", ChronoUnit.DAYS.between(LocalDate.now(), contract.getDateFinContrat()));
                    return alert;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(alertData);
    }
}