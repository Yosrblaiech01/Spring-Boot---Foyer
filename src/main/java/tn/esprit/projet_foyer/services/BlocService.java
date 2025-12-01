package tn.esprit.projet_foyer.services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.projet_foyer.Repositories.BlocRepository;
import tn.esprit.projet_foyer.Repositories.FoyerRepository;
import tn.esprit.projet_foyer.dto.BlocDTO;
import tn.esprit.projet_foyer.entities.Bloc;
import tn.esprit.projet_foyer.entities.Foyer;

import java.util.List;
import java.util.stream.Collectors;


@Service
@AllArgsConstructor

public class BlocService implements IBlocService{


    final BlocRepository blocRepository;
    final FoyerRepository foyerRepository;
    @Override
    public Bloc AddOrUpdatebloc(Bloc bloc) {
        return  blocRepository.save(bloc);
    }

    @Override
    public void deletebloc(long id) {
        blocRepository.deleteById(id);

    }

    @Override
    public List<Bloc> FindAllBloc() {
        return blocRepository.findAll();
    }

    @Override
    public Bloc FindBlocById(long id) {
        return blocRepository.findById(id).get();
    }



    private BlocDTO convertToDto(Bloc bloc) {
        return new BlocDTO(bloc.getNomBloc());
    }
    @Override
    public List<BlocDTO> afficherBlocsDto() {
        return blocRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public BlocDTO afficherBlocDtoById(Long id) {
        Bloc bloc = blocRepository.findById(id).get();
        return convertToDto(bloc);
    }

    @Override
    public Bloc creerBloccFoyer(Bloc bloc) {
               return blocRepository.save(bloc);
    }


    @Override
    public Bloc affecterBlocAFoyer(Long idBloc, Long idFoyer) {
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new IllegalArgumentException("Bloc introuvable"));
        Foyer foyer = foyerRepository.findById(idFoyer)
                .orElseThrow(() -> new IllegalArgumentException("Foyer introuvable"));
        bloc.setFoyer(foyer);
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc desaffecterBlocDeFoyer(Long idBloc) {
        Bloc bloc = blocRepository.findById(idBloc)
                .orElseThrow(() -> new IllegalArgumentException("Bloc introuvable"));
        bloc.setFoyer(null);
        return blocRepository.save(bloc);
    }

    @Override
    public List<Bloc> getBlocsNonAffectes() {
        return blocRepository.findByFoyerIsNull();
    }

    @Override
    public List<Bloc> getBlocsCapaciteSup(int capacite) {
        return blocRepository.findByCapaciteGreaterThan(capacite);
    }

    @Override
    public List<Bloc> getBlocsNomCommencePar(String prefixe) {
        return blocRepository.findByNomBlocStartingWith(prefixe);
    }

    @Override
    public List<Bloc> getBlocsNomCommenceParEtCapSup(String prefixe, int capacite) {
        return blocRepository.findByNomBlocStartingWithAndCapaciteGreaterThan(prefixe, capacite);
    }

    @Override
    public List<Bloc> getBlocsNomCommenceParA() {
        return blocRepository.findByNomBlocStartingWithIgnoreCase("A");
    }

    @Override
    public List<Bloc> getBlocsNomCommenceParAEtCapSup30() {
        return blocRepository.findByNomBlocStartingWithIgnoreCaseAndCapaciteGreaterThan("A", 30);
    }

    @Override
    public List<Bloc> getBlocsCapaciteSup30() {
        return blocRepository.findByCapaciteGreaterThan(30);
    }


}
