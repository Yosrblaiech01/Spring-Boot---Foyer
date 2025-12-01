package tn.esprit.projet_foyer.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.Set;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor

public class Reservation {
        @Id
        String    idReservation;
         Date anneeUnicversite;
         boolean estValide;


         @ManyToMany(cascade = CascadeType.ALL)
         Set<Etudiant> etudiant =new java.util.HashSet<Etudiant>();
    ;
}
