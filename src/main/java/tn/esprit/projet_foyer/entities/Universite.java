package tn.esprit.projet_foyer.entities;

import jakarta.persistence.*;
import lombok.*;


    @Entity
    @Getter
    @Setter
    @ToString
    @AllArgsConstructor
    @NoArgsConstructor

    public class Universite {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        long idUniversite;
        String nameUniversite;
        String address;

        @OneToOne
        Foyer foyer;

}
