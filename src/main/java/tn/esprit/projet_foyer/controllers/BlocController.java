package tn.esprit.projet_foyer.controllers;


import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.projet_foyer.dto.BlocDTO;
import tn.esprit.projet_foyer.entities.Bloc;
import tn.esprit.projet_foyer.services.IBlocService;

import java.util.List;

@RestController
@RequestMapping("/BlocController")
@AllArgsConstructor
@Tag(name="BLOC")

public class BlocController {
  final   IBlocService blocService;
    @PostMapping("/addBloc")
    Bloc addBloc(@RequestBody Bloc bloc) {
        return blocService.AddOrUpdatebloc(bloc);

    }


    @PutMapping("/updateBloc")
    Bloc updateBloc(@RequestBody Bloc bloc) {
        return blocService.AddOrUpdatebloc(bloc);

    }

    @DeleteMapping("/deleteBloc/{idBloc}")
    void deleteBloc(@PathVariable int idBloc) {
       blocService.deletebloc(idBloc);
    }

    @GetMapping("/getAllBloc")
    List<Bloc> getAllBloc() {
        return blocService.FindAllBloc();
    }


    @GetMapping("/getBloc/{idBloc}")
    Bloc getBloc(@PathVariable int idBloc) {
        return blocService.FindBlocById(idBloc);
    }


    @GetMapping("/getAllBlocsDTO")
    List<BlocDTO> getAllBlocsDto() {
        return blocService.afficherBlocsDto();
    }

    @GetMapping("/getBlocDTOById/{id}")
    BlocDTO getBlocDtoById(@PathVariable("id") Long id) {
        return blocService.afficherBlocDtoById(id);
    }



    @PostMapping("/addBlocFloyer")
    void creerBloccFoyer(@RequestBody Bloc bloc) {
        blocService.creerBloccFoyer(bloc);
    }


    @PutMapping("/affecterBlocFoyer/{idBloc}/{idFoyer}")
    void affecterBlocAFoyer(@PathVariable("idBloc") Long idBloc,
                            @PathVariable("idFoyer") Long idFoyer) {
        blocService.affecterBlocAFoyer(idBloc, idFoyer);
    }


    @PutMapping("/desaffecterBlocFoyer/{idBloc}")
    void desaffecterBlocDeFoyer(@PathVariable("idBloc") Long idBloc) {
        blocService.desaffecterBlocDeFoyer(idBloc);
    }

    @GetMapping("/nonAffectes")
    List<Bloc> getBlocsNonAffectes() {
        return blocService.getBlocsNonAffectes();
    }

    @GetMapping("/capaciteSup/{capacite}")
    List<Bloc> getBlocsCapaciteSup(@PathVariable int capacite) {
        return blocService.getBlocsCapaciteSup(capacite);
    }

    @GetMapping("/nomCommencePar/{prefixe}")
    List<Bloc> getBlocsNomCommencePar(@PathVariable String prefixe) {
        return blocService.getBlocsNomCommencePar(prefixe);
    }

    @GetMapping("/nomCommencePar/{prefixe}/capaciteSup/{capacite}")
    List<Bloc> getBlocsNomCommenceParEtCapSup(@PathVariable String prefixe,
                                              @PathVariable int capacite) {
        return blocService.getBlocsNomCommenceParEtCapSup(prefixe, capacite);
    }

    @GetMapping("/nomCommenceParA")
    List<Bloc> getBlocsNomCommenceParA() {
        return blocService.getBlocsNomCommenceParA();
    }

    @GetMapping("/nomCommenceParA/capaciteSup30")
    List<Bloc> getBlocsNomCommenceParAEtCapSup30() {
        return blocService.getBlocsNomCommenceParAEtCapSup30();
    }

    @GetMapping("/capaciteSup30")
    List<Bloc> getBlocsCapaciteSup30() {
        return blocService.getBlocsCapaciteSup30();
    }



}
