package tn.esprit.projet_foyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.projet_foyer.Repositories.ChambreRepository;
import tn.esprit.projet_foyer.Repositories.ReservationRepository;
import tn.esprit.projet_foyer.entities.Chambre;
import tn.esprit.projet_foyer.entities.Reservation;
import tn.esprit.projet_foyer.entities.TypeCambre;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;


@Service
@AllArgsConstructor

public class ChambreService implements IChambreService {

    final ChambreRepository chambreRepository;
    final ReservationRepository reservationRepository;
    @Override
    public Chambre AddOrUpdateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(long id) {
        chambreRepository.deleteById(id);

    }

    @Override
    public List<Chambre> FindAllChambre() {
        return chambreRepository.findAll();
    }

    @Override
    public Chambre FindChambreById(long id) {
        return chambreRepository.findById(id).get();
    }

    @Override
    public Chambre creerChambreAvecReservation(Chambre chambre, Reservation reservation) {
        Reservation savedReservation = reservationRepository.save(reservation);

        if (chambre.getReservations() == null) {
            chambre.setReservations(new HashSet<>());
        }

        chambre.getReservations().add(savedReservation);

        return chambreRepository.save(chambre);
    }


    @Override
    public Chambre reserverChambre(Long idChambre, String idReservation) {
        Chambre chambre = chambreRepository.findById(idChambre).get();
        Reservation reservation = reservationRepository.findById(idReservation).get();

        if (chambre.getReservations() == null) {
            chambre.setReservations(new HashSet<>());
        }

        chambre.getReservations().add(reservation);

        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre annulerReservation(Long idChambre, String idReservation) {
        Chambre chambre = chambreRepository.findById(idChambre).get();
        Reservation reservation = reservationRepository.findById(idReservation).get();


        if (chambre.getReservations() != null) {
            chambre.getReservations().remove(reservation);
        }

        return chambreRepository.save(chambre);
    }

    @Override
    public List<Chambre> getByType(TypeCambre typeCambre) {
        return chambreRepository.findByTypeCambre(typeCambre);
    }

    @Override
    public Optional<Chambre> getByNumeroChambre(long numeroChambre) {
        return chambreRepository.findByNumeroChambre(numeroChambre);
    }

    @Override
    public Chambre findChambreByEtudiantCin(Long cin) {
        return chambreRepository.findChambreByEtudiantCin(cin);
    }
}



