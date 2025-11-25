package com.example.potilaskanta.moduuli;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@NoArgsConstructor
@Data
public class Henkilokunta {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
   private long id;

    String nimi;
    String sukunimi;
    String ammattinimike; // esim lääkäri, fyssari, hoitaja yms


    @ManyToMany
    @JoinTable(
           // monen suhde moneen -> henkilokunta-yksikko
    name = "henkilokunta-yksikko",
    joinColumns = @JoinColumn(name = "henkilokunta_id"),
    inverseJoinColumns = @JoinColumn(name = "yksikko_id")
    )

    @JsonIgnore
    private List<Hoitoyksikko> yksikot;



    @ManyToMany
    @JoinTable(
            // monen suhde moneen -> henkilokunta-hoitojakso
    name = "henkilokunta-hoitojakso",
    joinColumns = @JoinColumn(name = "henkilokunta_id"),
    inverseJoinColumns = @JoinColumn(name = "hoitojakso_id")
    )
    @JsonIgnore
    private List<Hoitojakso> hoitojaksot;


}
