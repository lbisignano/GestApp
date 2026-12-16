package it.sabanet.repository;

import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DipendenteRepository extends JpaRepository<Dipendente, String> {
    List<Dipendente> findByReparto(String reparto);

    @Query(value = "SELECT d FROM Dipendente d WHERE NOT EXISTS (SELECT 1 FROM Assegnazione a WHERE a.dipendente=d)")
    List<Dipendente> findDipendentiSenzaAssegnazioni();

    @Query(value = "SELECT d.* FROM dipendenti d " +
            "INNER JOIN assegnazioni a ON d.id = a.dipendente_id " +
            "WHERE a.progetto_id = :progettoId",
            nativeQuery = true)
    List<Dipendente> findByProgettoId(@Param("progettoId") String id);

}
