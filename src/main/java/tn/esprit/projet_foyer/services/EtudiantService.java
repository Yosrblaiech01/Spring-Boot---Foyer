package tn.esprit.projet_foyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.projet_foyer.Repositories.EtudiantRepository;
import tn.esprit.projet_foyer.entities.Etudiant;

import java.util.List;

@Service
@AllArgsConstructor
public class EtudiantService implements IEtudiantService{

    final EtudiantRepository etudiantRepository;

    @Override
    public Etudiant AddOrUpdateEtudiant(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public void deleteEtudiant(long id) {
        etudiantRepository.deleteById(id);

    }

    @Override
    public List<Etudiant> FindAllEtudiant() {
        return etudiantRepository.findAll();
    }

    @Override
    public Etudiant FindEtudiantById(long id) {
        return etudiantRepository.findById(id).get();
    }
}
