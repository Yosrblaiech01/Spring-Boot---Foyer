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
public class Chambre {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        long idChambre;
        long numeroChambre;
        @Enumerated(EnumType.STRING)
        TypeCambre typeCambre;

        @ManyToOne
        @JsonIgnore
        Bloc blocs ;

        @OneToMany(cascade = CascadeType.ALL)
        Set<Reservation> reservations;
}
