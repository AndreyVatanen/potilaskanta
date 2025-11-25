package com.example.potilaskanta.moduuli;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class LaakeLista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    String laakkeennimi; // esim panadol
    String vahvuus; // esim 1g
    String laakarinOhje; // esim 1tbl 3x/vrk kovaan polvikipuun


    @ManyToOne
    @JoinColumn(name = "potilas_id")
    @JsonBackReference("laake-potilas")
    Potilas potilas;

}
