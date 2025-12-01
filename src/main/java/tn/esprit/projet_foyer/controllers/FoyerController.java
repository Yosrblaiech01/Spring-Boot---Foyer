package tn.esprit.projet_foyer.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.projet_foyer.entities.Foyer;
import tn.esprit.projet_foyer.services.IFloyerService;

import java.util.List;

@RestController
@RequestMapping("/FloyerController")
@AllArgsConstructor


public class FoyerController {
    final IFloyerService foyerService;
  /*  @PostMapping("/addFoyer")
    Foyer addFoyer(@RequestBody Foyer foyer) {
        return foyerService.AddOrUpdateFoyer(foyer);
    }*/


    @PutMapping("/updateFoyer")
    Foyer updateFoyer(@RequestBody Foyer foyer) {
        return foyerService.AddOrUpdateFoyer(foyer);

    }

    @DeleteMapping("/deleteFoyer/{idFoyer}")
    void deleteFoyer(@PathVariable int idFoyer) {
        foyerService.deleteFoyer(idFoyer);

    }

    @GetMapping("/getAllidFoyer")
    List<Foyer> getAllFoyer() {
        return foyerService.FindAllFoyer();
    }


    @GetMapping("/getFoyer/{idFoyer}")
    Foyer getFoyer(@PathVariable int idFoyer) {
        return foyerService.FindFoyerById(idFoyer);
    }

}
