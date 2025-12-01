package tn.esprit.projet_foyer.Repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.projet_foyer.entities.Chambre;
import tn.esprit.projet_foyer.entities.TypeCambre;

import java.util.List;
import java.util.Optional;

@Repository


public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findByTypeCambre(TypeCambre typeCambre);
    Optional<Chambre> findByNumeroChambre(Long numeroChambre);

    @Query("SELECT DISTINCT c FROM Chambre c " +
            "JOIN c.reservations r " +
            "JOIN r.etudiant e " +
            "WHERE e.cin = :cin")
    Chambre findChambreByEtudiantCin(@Param("cin") Long cin);
}
