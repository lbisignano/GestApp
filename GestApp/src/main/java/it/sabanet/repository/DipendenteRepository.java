package it.sabanet.repository;

import it.sabanet.model.entity.Dipendente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DipendenteRepository extends JpaRepository<Dipendente, String> {
    List<Dipendente> findByReparto(String reparto);

    @Query(value = "SELECT d FROM Dipendente d WHERE NOT EXISTS (SELECT 1 FROM Assegnazione a WHERE a.dipendente=d)")
    List<Dipendente> findDipendentiSenzaAssegnazioni();

    //dipendenti di un progetto
    @Query(value = "SELECT d.* FROM dipendenti d " +
            "INNER JOIN assegnazioni a ON d.id = a.dipendente_id " +
            "WHERE a.progetto_id = :progettoId",
            nativeQuery = true)
    List<Dipendente> findByProgettoId(@Param("progettoId") String id);

    //aggiornamento di un dipendente
    @Modifying(clearAutomatically = true)
    @Query(value="UPDATE Dipendente dip SET dip.nome = COALESCE(:nome, dip.nome), dip.cognome = COALESCE(:cognome, dip.cognome)," +
            "dip.email = COALESCE(:email, dip.email), dip.reparto = COALESCE(:reparto, dip.reparto), dip.ruolo = COALESCE(:ruolo, dip.ruolo)" +
            "WHERE dip.id =  :id")
    void aggiornaDipendente(@Param("nome") String nome, @Param("cognome") String cognome,
                                  @Param("email") String email, @Param("reparto") String reparto,
                                  @Param("ruolo") String ruolo, @Param("id") String id);


    //dipendenti di progetto
    @Query(value = "SELECT a.dipendente FROM Assegnazione a WHERE a.progetto.id=:id")
    List<Dipendente> findDipendentiDiProgetto(@Param("id")String id);

    @Query(value = "SELECT a.oreAllocate FROM Assegnazione a WHERE a.dipendente.id=:dipendenteId AND a.progetto.id =:progettoId")
    Integer findOreAllocateByDipendenteId(@Param("dipendenteId")String dipendenteId,
                                          @Param("progettoId")String progettoId);

}
