package tn.esprit.projet_foyer.services;

import tn.esprit.projet_foyer.entities.Etudiant;
import tn.esprit.projet_foyer.entities.Foyer;

import java.util.List;

public interface IFloyerService {


    Foyer AddOrUpdateFoyer(Foyer foyer);
    void deleteFoyer(long id);
    List<Foyer> FindAllFoyer();
    Foyer FindFoyerById(long id);
}
