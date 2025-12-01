package tn.esprit.projet_foyer.services;

import tn.esprit.projet_foyer.entities.Chambre;
import tn.esprit.projet_foyer.entities.Etudiant;

import java.util.List;

public interface IEtudiantService {


    Etudiant AddOrUpdateEtudiant(Etudiant etudiant);
    void deleteEtudiant(long id);
    List<Etudiant> FindAllEtudiant();
    Etudiant FindEtudiantById(long id);
}
