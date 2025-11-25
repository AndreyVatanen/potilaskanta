package com.example.potilaskanta.moduuli;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Diagnoosi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String koodi;
    private String nimi;
    private String kuvaus;


    @ManyToOne
    @JoinColumn(name = "potilas_id")

    // tietyllä diagnoosilla vain yksi potilas -> estetään rekursio
    @JsonBackReference("diag-potilas")
    private Potilas potilas;
}
