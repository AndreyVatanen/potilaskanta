package com.example.potilaskanta.moduuli;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
public class Hoitoyksikko {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    String nimi;
    String hyvinvointialue;
    String osoite;



    // hoitavalla yksikolla voi olla useampi eri hoitojakso
    @ManyToMany(mappedBy = "hoitavataho")
    @JsonIgnore
    private List<Hoitojakso> hoitojaksot;



    @ManyToMany(mappedBy = "yksikot")
    @JsonIgnore
    private List<Henkilokunta> henkilokunta;
}
