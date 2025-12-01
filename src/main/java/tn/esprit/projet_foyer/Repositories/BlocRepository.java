package tn.esprit.projet_foyer.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.projet_foyer.entities.Bloc;

import java.util.List;

@Repository
public interface BlocRepository extends JpaRepository<Bloc, Long>{
    List<Bloc> findByFoyerIsNull();
    List<Bloc> findByCapaciteGreaterThan(int capacite);
    List<Bloc> findByNomBlocStartingWith(String start);
    List<Bloc> findByNomBlocStartingWithAndCapaciteGreaterThan(String start, int capacite);
    List<Bloc> findByNomBlocStartingWithIgnoreCase(String start);
    List<Bloc> findByNomBlocStartingWithIgnoreCaseAndCapaciteGreaterThan(String start, int capacite);
}