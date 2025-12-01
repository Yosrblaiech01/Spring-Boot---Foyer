package tn.esprit.projet_foyer.services;

import tn.esprit.projet_foyer.dto.BlocDTO;
import tn.esprit.projet_foyer.entities.Bloc;


import java.util.List;

public interface IBlocService {

    Bloc AddOrUpdatebloc(Bloc bloc);
    void deletebloc(long id);
    List<Bloc> FindAllBloc();
    Bloc FindBlocById(long id);

    List<BlocDTO> afficherBlocsDto();
    BlocDTO afficherBlocDtoById(Long id);



    Bloc creerBloccFoyer(Bloc bloc);
    Bloc affecterBlocAFoyer(Long idBloc, Long idFoyer);
    Bloc desaffecterBlocDeFoyer(Long idBloc);
    List<Bloc> getBlocsNonAffectes();
    List<Bloc> getBlocsCapaciteSup(int capacite);
    List<Bloc> getBlocsNomCommencePar(String prefixe);
    List<Bloc> getBlocsNomCommenceParEtCapSup(String prefixe, int capacite);
    List<Bloc> getBlocsNomCommenceParA();
    List<Bloc> getBlocsNomCommenceParAEtCapSup30();
    List<Bloc> getBlocsCapaciteSup30();

   /* List<Bloc> getBlocsNonAffectes();
    List<Bloc> getBlocsCapaciteSup30();
    List<Bloc> getBlocsNomCommenceParA();
    List<Bloc> getBlocsNomCommenceParAEtCapSup30();
*/

  /*  List<Bloc> findByFoyerIsNull();
    List<Bloc> findByCapaciteBlocGreaterThan(int capacite);
    List<Bloc> findByNomBlocStartingWith(String start);
    List<Bloc> findByNomBlocStartingWithAndCapaciteBlocGreaterThan(String start, int capacite);
*/
}
