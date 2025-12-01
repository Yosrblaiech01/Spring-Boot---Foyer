package tn.esprit.projet_foyer.services;

import tn.esprit.projet_foyer.entities.Chambre;
import tn.esprit.projet_foyer.entities.Reservation;
import tn.esprit.projet_foyer.entities.TypeCambre;

import java.util.List;
import java.util.Optional;

public interface IChambreService {

    Chambre AddOrUpdateChambre(Chambre chambre);
    void deleteChambre(long id);
    List<Chambre> FindAllChambre();
    Chambre FindChambreById(long id);


    Chambre creerChambreAvecReservation(Chambre chambre, Reservation reservation);
    Chambre reserverChambre(Long idChambre, String idReservation);
    Chambre annulerReservation(Long idChambre, String idReservation);


    List<Chambre> getByType(TypeCambre typeCambre);
    Optional<Chambre> getByNumeroChambre(long numeroChambre);

    Chambre findChambreByEtudiantCin(Long cin);

}


