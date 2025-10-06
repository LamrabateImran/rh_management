package com.rh_management.contract.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "employees")
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "employee_id")
    private Long employeeId;

    @Column(name = "num", length = 10)
    private String num;

    @Column(name = "ref_matricule", length = 20)
    private String refMatricule;

    @Column(name = "nom", length = 100)
    private String nom;

    @Column(name = "prenom", length = 100)
    private String prenom;

    @Column(name = "genre", length = 1)
    private String genre;

    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    @Column(name = "lieu_naissance", length = 200)
    private String lieuNaissance;

    @Column(name = "adresse")
    private String adresse;

    @Column(name = "nationalite", length = 50)
    private String nationalite;

    @Column(name = "telephone", length = 50)
    private String telephone;

    @Column(name = "statut_familial", length = 50)
    private String statutFamilial;

    @Column(name = "nbr_enfants")
    private Integer nbrEnfants;

    @Column(name = "cni", length = 50)
    private String cni;

    @Column(name = "permis", length = 50)
    private String permis;

    @Column(name = "passeport", length = 50)
    private String passeport;

    @Column(name = "cnss", length = 50)
    private String cnss;

    @Column(name = "niu", length = 50)
    private String niu;

    @Column(name = "rib", length = 50)
    private String rib;

    @Column(name = "code_banque", length = 10)
    private String codeBanque;

    @Column(name = "code_agence", length = 10)
    private String codeAgence;

    @Column(name = "num_compte", length = 20)
    private String numCompte;

    @Column(name = "cle_rib", length = 5)
    private String cleRib;

    @Column(name = "ctrl_passerelle", length = 10)
    private String ctrlPasserelle;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference // Add this
    private List<Contract> contracts;
}