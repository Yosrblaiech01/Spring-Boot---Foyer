package tn.esprit.projet_foyer.controllers;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.projet_foyer.entities.Chambre;
import tn.esprit.projet_foyer.entities.Reservation;
import tn.esprit.projet_foyer.entities.TypeCambre;
import tn.esprit.projet_foyer.services.IChambreService;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/ChambreController")
@AllArgsConstructor

public class ChambreController {

    final IChambreService ChambreService;
    /*@PostMapping("/addChambre")
    Chambre addChambre(@RequestBody Chambre chambre) {
        return ChambreService.AddOrUpdateChambre(chambre);
    }*/

    @PutMapping("/updateChambre")
    Chambre updateChambre(@RequestBody Chambre chambre) {
        return ChambreService.AddOrUpdateChambre(chambre);
    }

    @DeleteMapping("/deleteChambre/{idChambre}")
    void deleteChambre(@PathVariable int idChambre) {
        ChambreService.deleteChambre(idChambre);

    }

    @GetMapping("/getAllChambre")
    List<Chambre> getAllChambre() {
        return ChambreService.FindAllChambre();

    }


    @GetMapping("/getChambre/{idChambre}")
    Chambre getChambre(@PathVariable int idChambre) {
        return ChambreService.FindChambreById(idChambre);
    }



    @PostMapping("/creerChambreReservation")
    public void  creerChambreAvecReservation(
            @RequestParam Long numeroChambre,
            @RequestParam TypeCambre typeC,
            @RequestParam String idReservation,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date anneeUniversitaire,
            @RequestParam boolean estValide) {

        // Création des objets
        Chambre chambre = new Chambre();
        chambre.setNumeroChambre(numeroChambre);
        chambre.setTypeCambre(typeC);

        Reservation reservation = new Reservation();
        reservation.setIdReservation(idReservation);
        reservation.setAnneeUnicversite(anneeUniversitaire);
        reservation.setEstValide(estValide);

        // Appel du service
        ChambreService.creerChambreAvecReservation(chambre, reservation);

    }


    @PutMapping("/ReserverChambre/{idChambre}/{idReservation}")
    void reserverChambre(@PathVariable("idChambre") Long idChambre,
                         @PathVariable("idReservation") String idReservation) {
        ChambreService.reserverChambre(idChambre, idReservation);
    }


    @PutMapping("/annulerReservation/{idChambre}/{idReservation}")
    void annulerReservation(@PathVariable("idChambre") Long idChambre,
                            @PathVariable("idReservation") String idReservation) {
        ChambreService.annulerReservation(idChambre, idReservation);
    }



    @GetMapping("/type/{type}")
    List<Chambre> getChambresByType(@PathVariable("type") TypeCambre type) {
        return ChambreService.getByType(type);
    }

    @GetMapping("/numero/{numeroChambre}")
    Chambre getChambreByNumero(@PathVariable Long numeroChambre) {
        return ChambreService.getByNumeroChambre(numeroChambre)
                .orElse(null);
    }




    @GetMapping("/byEtudiantCin/{cin}")
    public Chambre getChambreByEtudiantCin(@PathVariable Long cin) {
        return ChambreService.findChambreByEtudiantCin(cin);
    }



}
