package tn.esprit.projet_foyer.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.projet_foyer.entities.Bloc;
import tn.esprit.projet_foyer.entities.Reservation;
import tn.esprit.projet_foyer.services.IBlocService;
import tn.esprit.projet_foyer.services.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/ReservationController")
@AllArgsConstructor


public class ReservationController {

    final IReservationService reservationService;
   /* @PostMapping("/addService")
    Reservation addReservation(@RequestBody Reservation reservation) {
        return reservationService.AddOrUpdateReservation(reservation);


    }*/


    @PutMapping("/updateReservation")
    Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.AddOrUpdateReservation(reservation);

    }

    @DeleteMapping("/deleteReservation/{idReservation}")
    void deleteReservation(@PathVariable String idReservation) {
        reservationService.deleteReservation(idReservation);
    }

    @GetMapping("/getAllReservation")
    List<Reservation> getAllReservation() {
        return reservationService.FindAllReservation();
    }


    @GetMapping("/getReservation/{idReservation}")
    Reservation getReservation(@PathVariable String idReservation) {
        return  reservationService.FindReservationById(idReservation);
    }


}
