package tn.esprit.projet_foyer.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import lombok.*;

import java.util.Set;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor


public class Foyer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idFoyer;
    String nomFoyer;

    long capaciteFoyer;

    @OneToOne(mappedBy = "foyer", cascade = CascadeType.ALL)
    @ToString.Exclude
    @JsonIgnore
    Universite universites;


    @OneToMany(mappedBy = "foyer", cascade = CascadeType.ALL)
    @JsonIgnore
    Set<Bloc> blocs;



}
