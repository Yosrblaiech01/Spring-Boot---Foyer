package tn.esprit.projet_foyer.Repositories;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.projet_foyer.entities.Universite;

import java.util.List;

@Repository


public interface UniversiteRepository extends JpaRepository<Universite, Long> {
    @Query("SELECT u FROM Universite u WHERE u.address =:adresse")
    List<Universite> retrieveUniversiteByAdresse(@Param("adresse")String adresse);




    @Query("SELECT u FROM Universite u WHERE u.address = ?1")
    List<Universite> retrieveUniversiteByAdresse1(String adresse);

    @Query(value = "SELECT * FROM Universite u WHERE u.address = :adresse",
            nativeQuery = true)
    List<Universite> retrieveUniversiteByAdresseNativ(@Param("adresse") String adresse);


    @Query("SELECT DISTINCT u FROM Universite u " +
            "JOIN u.foyer f " +
            "JOIN f.blocs b " +
            "WHERE b.nomBloc = :nomBloc")
    List<Universite> retrieveUniversitesByNomBloc(@Param("nomBloc") String nomBloc);


    @Query("SELECT DISTINCT u FROM Universite u " +
            "JOIN u.foyer f " +
            "JOIN f.blocs b " +
            "WHERE b.nomBloc = :nomBloc AND b.capacite > :capacite")
    List<Universite> retrieveUniversitesByNomBlocAndCapacite(
            @Param("nomBloc") String nomBloc,
            @Param("capacite") long capacite
    );

/*
    @Query(value = "SELECT DISTINCT u.* FROM universite u " +
            "INNER JOIN foyer f ON u.foyer_id = f.idFoyer " +
            "INNER JOIN bloc b ON b.foyer_id = f.idFoyer " +
            "WHERE b.nom_bloc = :nomBloc AND b.capacite > :capacite",
            nativeQuery = true)
    List<Universite> retrieveUniversitesByNomBlocAndCapaciteNative(
            @Param("nomBloc") String nomBloc,
            @Param("capacite") long capacite
    );*/

    @Modifying
    @Transactional
    @Query("UPDATE Universite u SET u.address = :adresse WHERE u.idUniversite = :idUniversite")
    int updateByAdresse(@Param("adresse") String adresse,
                                  @Param("idUniversite") Long idUniversite);



    @Modifying
    @Transactional
    @Query(value = "UPDATE universite " +
            "SET address = :adresse " +
            "WHERE id_universite = :idUniversite",
            nativeQuery = true)
    int updateByAdresseNative(@Param("adresse") String adresse,
                                        @Param("idUniversite") Long idUniversite);

    @Modifying
    @Transactional
    @Query("DELETE FROM Universite u WHERE u.address = :adresse")
    int deleteByAdresse1(@Param("adresse") String adresse);


    @Modifying
    @Transactional
    @Query("DELETE FROM Universite u WHERE u.address = ?1")
    int deleteByAdresse2(String adresse);


    @Modifying
    @Transactional
    @Query(value = "DELETE FROM universite u WHERE u.address = :adresse",
            nativeQuery = true)
    int deleteByAdresseNative(@Param("adresse") String adresse);


    @Modifying
    @Transactional
    @Query(value = "INSERT INTO universite(name_universite, address) " +
            "VALUES (:nomUniversite, :adresse)",
            nativeQuery = true)
    void insertUniversite(@Param("nomUniversite") String nomUniversite,
                          @Param("adresse") String adresse);




}
