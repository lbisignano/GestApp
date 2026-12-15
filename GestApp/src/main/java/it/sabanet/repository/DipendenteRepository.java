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

    @Query(value="SELECT * FROM progetti p WHERE p.id =:id", nativeQuery = true)
    Progetto findProgettoId(@Param("id") String id);

}
