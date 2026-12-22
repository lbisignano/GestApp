package it.sabanet.repository;

import it.sabanet.model.entity.Assegnazione;
import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AssegnazioneRepository extends JpaRepository<Assegnazione, String> {
    //query aggiunta per ottenere il numero di ore totale del dipendente
    @Query(value = "SELECT SUM(a.oreAllocate) FROM Assegnazione a WHERE a.dipendente=:d")
    Integer totaleOrePerDipendente(@Param("d") Dipendente d);


    //progetto con più ore assegnate
    @Query(value = "SELECT p.* " +
            "FROM progetti p " +
            "JOIN assegnazioni a ON p.id = a.progetto_id " +
            "GROUP BY p.id " +
            "HAVING SUM(a.ore_allocate) = (" +
            "    SELECT MAX(totale_ore) " +
            "    FROM (" +
            "        SELECT SUM(ore_allocate) AS totale_ore " +
            "        FROM assegnazioni " +
            "        GROUP BY progetto_id" +
            "    ) subquery_ore)", nativeQuery = true)
    Progetto progettoConPiuOre();


    @Query(value = "SELECT p\n" +
            "FROM Progetto p\n" +
            "WHERE p.stato=it.sabanet.model.StatoProgetto.IN_CORSO AND EXISTS(\n" +
            "\tSELECT 1\n" +
            "\tFROM Assegnazione a\n" +
            "\tWHERE a.progetto=p\n" +
            ")")
    List<Progetto> progettiInCorsoAssegnati();

    //assegnazione esistente
    Assegnazione findByDipendenteIdAndProgettoId(String dipendenteId, String progettoId);



}
