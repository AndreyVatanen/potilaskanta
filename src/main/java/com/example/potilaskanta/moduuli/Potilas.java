package com.example.potilaskanta.moduuli;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Potilas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String etunimi;
    private String sukunimi;


    // ei näy JSONILLE // korjattava
    //@JsonIgnore
    //private Long henkilotunnus;
    //private String osoite;
    //private String puhelinnumero;

    //jatkokehityksessa voitaisiin luoda salauskerros, jossa yllämainitut tiedot salataan.


    // potilaalla voi olla useampi diagnoosi
    @OneToMany(mappedBy = "potilas", cascade = CascadeType.ALL)
    @JsonManagedReference("diag-potilas")
    private List<Diagnoosi> diagnoosit;

    // potilaalla voi olla useampi lääke
    @OneToMany(mappedBy = "potilas", cascade = CascadeType.ALL)
    @JsonManagedReference("laake-potilas")
    private List<LaakeLista> lääkkeet;

    // potilaalla voi olla useampi eri hoitojakso
    @OneToMany(mappedBy = "potilas", cascade = CascadeType.ALL)
    @JsonManagedReference("hoitojakso-potilas")
    private List<Hoitojakso> hoitojaksot;




}
