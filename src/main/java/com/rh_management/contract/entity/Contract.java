package com.rh_management.contract.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "contracts")
@Data
public class Contract {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contract_id")
    private Long contractId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    @JsonBackReference
    private Employee employee;

    @Column(name = "contrat_aet_num")
    private Integer contratAetNum;

    @Column(name = "statut", length = 20)
    private String statut;

    @Column(name = "statut_actuel", length = 20)
    private String statutActuel;

    @Column(name = "poste", length = 100)
    private String poste;

    @Column(name = "departement", length = 100)
    private String departement;

    @Column(name = "affectation", length = 100)
    private String affectation;

    @Column(name = "date_contrat")
    private LocalDate dateContrat;

    @Column(name = "type_contrat", length = 50)
    private String typeContrat;

    @Column(name = "nature_contrat", length = 50)
    private String natureContrat;

    @Column(name = "duree_contrat")
    private Integer dureeContrat;

    @Column(name = "periode_essai")
    private Integer periodeEssai;

    @Column(name = "categorie", length = 10)
    private String categorie;

    @Column(name = "salaire_base", precision = 12, scale = 2)
    private BigDecimal salaireBase;

    @Column(name = "sursalaire", precision = 12, scale = 2)
    private BigDecimal sursalaire;

    @Column(name = "prime_transport", precision = 12, scale = 2)
    private BigDecimal primeTransport;

    @Column(name = "prime_responsabilite", precision = 12, scale = 2)
    private BigDecimal primeResponsabilite;

    @Column(name = "salaire_net", precision = 12, scale = 2)
    private BigDecimal salaireNet;

    @Column(name = "date_fin_contrat")
    private LocalDate dateFinContrat;

    @Column(name = "notif_fin_contrat")
    private LocalDate notifFinContrat;

    @Column(name = "date_fin_essai")
    private LocalDate dateFinEssai;

    @Column(name = "motif_arret", length = 100)
    private String motifArret;

    @Column(name = "date_arret")
    private LocalDate dateArret;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}