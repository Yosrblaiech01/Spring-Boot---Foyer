package tn.esprit.projet_foyer.services;

import org.springframework.data.repository.query.Param;
import tn.esprit.projet_foyer.entities.Foyer;
import tn.esprit.projet_foyer.entities.Reservation;
import tn.esprit.projet_foyer.entities.Universite;

import java.util.List;

public interface IUniversiteService {

    Universite AddOrUpdateUniversite(Universite universite);
    void deleteUniversite(long id);
    List<Universite> FindAllUniversite();
    Universite FindUniversiteById(long id);

    List<Universite> retrieveUniversiteByAdresse(String adresse);
    List<Universite> retrieveUniversiteByAdresse1(String adresse);
    List<Universite> retrieveUniversiteByAdresseNativ( String adresse);
    List<Universite> retrieveUniversitesByNomBloc(String nomBloc);

    List<Universite> retrieveUniversitesByNomBlocAndCapacite(String nomBloc, long capacite);
 //   List<Universite> retrieveUniversitesByNomBlocAndCapaciteNative(String nomBloc, long capacite);


    int updateByAdresse(String adresse, Long idUniversite);
    int updateByAdresseNative(String adresse, Long idUniversite);

    int deleteByAdresse1(String adresse);
    int deleteByAdresse2(String adresse);
    int deleteByAdresseNative(String adresse);


    void insertUniversite(String nomUniversite, String adresse);

}
