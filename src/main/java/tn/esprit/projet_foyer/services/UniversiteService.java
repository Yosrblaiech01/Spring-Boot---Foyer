package tn.esprit.projet_foyer.services;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.projet_foyer.Repositories.UniversiteRepository;
import tn.esprit.projet_foyer.entities.Universite;

import java.util.List;

@Service
@AllArgsConstructor
public class UniversiteService implements IUniversiteService {

    final UniversiteRepository universiteRepository;
    @Override
    public Universite AddOrUpdateUniversite(Universite universite) {
        return universiteRepository.save(universite);
    }

    @Override
    public void deleteUniversite(long id) {
        universiteRepository.deleteById(id);

    }

    @Override
    public List<Universite> FindAllUniversite() {
        return universiteRepository.findAll();
    }

    @Override
    public Universite FindUniversiteById(long id) {
        return universiteRepository.findById(id).get();
    }

    @Override
    public List<Universite> retrieveUniversiteByAdresse(String adresse) {
        return universiteRepository.retrieveUniversiteByAdresse(adresse);
    }

    @Override
    public List<Universite> retrieveUniversiteByAdresse1(String adresse) {
        return universiteRepository.retrieveUniversiteByAdresse1(adresse);
    }

    @Override
    public List<Universite> retrieveUniversiteByAdresseNativ( String adresse){
        return universiteRepository.retrieveUniversiteByAdresseNativ(adresse);
    }

    @Override
    public  List<Universite> retrieveUniversitesByNomBloc(String nomBloc){
        return universiteRepository.retrieveUniversitesByNomBloc(nomBloc);
    }

    @Override
    public List<Universite> retrieveUniversitesByNomBlocAndCapacite(String nomBloc, long capacite) {
        return universiteRepository.retrieveUniversitesByNomBlocAndCapacite(nomBloc, capacite);
    }

   /* @Override
    public List<Universite> retrieveUniversitesByNomBlocAndCapaciteNative(String nomBloc, long capacite) {
       return universiteRepository.retrieveUniversitesByNomBlocAndCapaciteNative(nomBloc, capacite);
    }*/

    @Override
    @Transactional
    public int updateByAdresse(String adresse, Long idUniversite) {
        return universiteRepository.updateByAdresse(adresse, idUniversite);
    }

    @Override
    public int updateByAdresseNative(String adresse, Long idUniversite) {
        return universiteRepository.updateByAdresseNative(adresse, idUniversite);
    }

    @Override
    public int deleteByAdresse1(String adresse) {
        return universiteRepository.deleteByAdresse1(adresse);
    }

    @Override
    public int deleteByAdresse2(String adresse) {
        return universiteRepository.deleteByAdresse2(adresse);
    }

    @Override
    public int deleteByAdresseNative(String adresse) {
        return universiteRepository.deleteByAdresseNative(adresse);
    }

    @Override
    public void insertUniversite(String nomUniversite, String adresse) {
        universiteRepository.insertUniversite(nomUniversite, adresse);
    }



}
