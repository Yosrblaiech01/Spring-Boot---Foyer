package tn.esprit.projet_foyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.projet_foyer.Repositories.FoyerRepository;
import tn.esprit.projet_foyer.entities.Foyer;

import java.util.List;

@Service
@AllArgsConstructor
public class FloyerService implements IFloyerService{

    FoyerRepository foyerRepository;
    @Override
    public Foyer AddOrUpdateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public void deleteFoyer(long id) {
        foyerRepository.deleteById(id);

    }

    @Override
    public List<Foyer> FindAllFoyer() {
        return foyerRepository.findAll();
    }

    @Override
    public Foyer FindFoyerById(long id) {
        return foyerRepository.findById(id).get();
    }
}
