package tn.esprit.projet_foyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.projet_foyer.Repositories.ReservationRepository;
import tn.esprit.projet_foyer.entities.Reservation;

import java.util.List;


@Service
@AllArgsConstructor
public class ReservationService implements IReservationService{

    final ReservationRepository reservationRepository;
    @Override
    public Reservation AddOrUpdateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(String id) {
        reservationRepository.deleteById(id);

    }

    @Override
    public List<Reservation> FindAllReservation() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation FindReservationById(String id) {
        return reservationRepository.findById(id).get();
    }
}
