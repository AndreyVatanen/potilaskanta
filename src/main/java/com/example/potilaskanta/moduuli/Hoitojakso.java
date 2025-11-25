package com.example.potilaskanta.moduuli;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class Hoitojakso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate aloituspvm;
    private LocalDate lopetuspvm;



    // joinaa tauluun potilas_id
    @JoinColumn(name = "potilas_id")
    @ManyToOne // potilalalla voi olla useita hoitojaksoja
    @JsonBackReference("hoitojakso-potilas")
    private Potilas potilas;



    // hoitojakso voi kuulua useampaan eri hoitoyksikkoon
    @ManyToMany
    @JoinTable(
            name = "hoitojakso_yksikko",
            joinColumns = @JoinColumn(name = "hoitojakso_id"),
            inverseJoinColumns = @JoinColumn(name = "yksikko_id")
    )

    @JsonIgnore
    private List<Hoitoyksikko> hoitavataho;


    @ManyToMany(mappedBy = "hoitojaksot")
    @JsonIgnore
    private List<Henkilokunta> henkilokunta;
}
