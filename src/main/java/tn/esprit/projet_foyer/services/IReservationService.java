package tn.esprit.projet_foyer.services;

import tn.esprit.projet_foyer.entities.Foyer;
import tn.esprit.projet_foyer.entities.Reservation;

import java.util.List;

public interface IReservationService {


    Reservation AddOrUpdateReservation(Reservation reservation);
    void deleteReservation(String id);
    List<Reservation> FindAllReservation();
    Reservation FindReservationById(String id);
}
