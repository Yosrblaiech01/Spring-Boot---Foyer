package tn.esprit.projet_foyer.controllers;


import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.projet_foyer.entities.Bloc;
import tn.esprit.projet_foyer.entities.Universite;
import tn.esprit.projet_foyer.services.IBlocService;
import tn.esprit.projet_foyer.services.IUniversiteService;

import java.util.List;

@RestController
@RequestMapping("/UniversiteController")
@AllArgsConstructor
public class UniversiteController {


    final IUniversiteService universiteService;


    @PostMapping("/addUniversite")
    Universite addUniversite(@RequestBody Universite universite) {
        return universiteService.AddOrUpdateUniversite(universite);

    }


    @PutMapping("/updateUniversite")
    Universite updateUniversite(@RequestBody Universite universite) {
        return universiteService.AddOrUpdateUniversite(universite);

    }

    @DeleteMapping("/deleteUniversite/{idUniversite}")
    void deleteUniversite(@PathVariable int idUniversite) {
        universiteService.deleteUniversite(idUniversite);
    }

    @GetMapping("/getAllUniversite")
    List<Universite> getAllUniversite() {
        return universiteService.FindAllUniversite();
    }


    @GetMapping("/getUniversite/{idUniversite}")
    Universite getUniversite(@PathVariable int idUniversite) {
        return universiteService.FindUniversiteById(idUniversite);
    }

    @GetMapping("/byAdresse/{adresse}")
    public List<Universite> getByAdresse(@PathVariable String adresse) {
        return universiteService.retrieveUniversiteByAdresse(adresse);
    }


    @GetMapping("/byAdresse1/{adresse}")
    public List<Universite> getByAdresse1(@PathVariable String adresse) {
        return universiteService.retrieveUniversiteByAdresse1(adresse);
    }

    @GetMapping("/byAdresseNativ/{adresse}")
    public List<Universite> getByAdresseNativ(@PathVariable String adresse) {
        return universiteService.retrieveUniversiteByAdresseNativ(adresse);
    }


    @GetMapping("/byNomBloc/{nomBloc}")
    public  List<Universite> getUniversitesByNomBloc(String nomBloc){
        return universiteService.retrieveUniversitesByNomBloc(nomBloc);
    }

    @GetMapping("/byNomBlocEtCapacite/{nomBloc}/{capacite}")
    public List<Universite> getByNomBlocAndCapacite(@PathVariable String nomBloc,
                                                    @PathVariable long capacite) {
        return universiteService.retrieveUniversitesByNomBlocAndCapacite(nomBloc, capacite);
    }

  /*  @GetMapping("/byNomBlocEtCapaciteNative/{nomBloc}/{capacite}")
    public List<Universite> getByNomBlocAndCapaciteNative(@PathVariable String nomBloc,
                                                    @PathVariable long capacite) {
        return universiteService.retrieveUniversitesByNomBlocAndCapaciteNative(nomBloc, capacite);
    }
*/


    @PutMapping("/updateAdresse/{idUniversite}/{adresse}")
    public int updateAdresse(@PathVariable Long idUniversite,
                                 @PathVariable String adresse) {
        return universiteService.updateByAdresse(adresse, idUniversite);
    }


    @PutMapping("/updateAdresseNative/{idUniversite}/{adresse}")
    public int updateAdresseNative(@PathVariable Long idUniversite,
                                   @PathVariable String adresse) {
        return universiteService.updateByAdresseNative(adresse, idUniversite);
    }



    @DeleteMapping("/deleteByAdresse1/{adresse}")
    public int deleteByAdresse1(@PathVariable String adresse) {
        return universiteService.deleteByAdresse1(adresse);
    }

    @DeleteMapping("/deleteByAdresse2/{adresse}")
    public int deleteByAdresse2(@PathVariable String adresse) {
        return universiteService.deleteByAdresse2(adresse);
    }

    // Native
    @DeleteMapping("/deleteByAdresseNative/{adresse}")
    public int deleteByAdresseNative(@PathVariable String adresse) {
        return universiteService.deleteByAdresseNative(adresse);
    }


    @PostMapping("/insertUniversite/{nomUniversite}/{adresse}")
    public void insertUniversite(@PathVariable String nomUniversite,
                                 @PathVariable String adresse) {
        universiteService.insertUniversite(nomUniversite, adresse);
    }


}
