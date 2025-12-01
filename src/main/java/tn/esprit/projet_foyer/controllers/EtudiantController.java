package tn.esprit.projet_foyer.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.projet_foyer.entities.Etudiant;
import tn.esprit.projet_foyer.services.IEtudiantService;

import java.util.List;

@RestController
@RequestMapping("/EtudiantController")
@AllArgsConstructor
public class EtudiantController {


    final IEtudiantService etudiantService;
    @PostMapping("/addEtudiant")
    Etudiant addEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.AddOrUpdateEtudiant(etudiant);
    }
    @PutMapping("/updateEtudiant")
    Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.AddOrUpdateEtudiant(etudiant);

    }

    @DeleteMapping("/deleteEtudiant/{idEtudiant}")
    void deleteEtudiant(@PathVariable int idEtudiant) {
        etudiantService.deleteEtudiant(idEtudiant);

    }

    @GetMapping("/getAllidEtudiant")
    List<Etudiant> getAllEtudiant() {
        return etudiantService.FindAllEtudiant();

    }


    @GetMapping("/getEtudiant/{idEtudiant}")
    Etudiant getEtudiant(@PathVariable int idEtudiant) {
        return etudiantService.FindEtudiantById(idEtudiant);
    }




}
