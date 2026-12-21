package it.sabanet.repository;

import it.sabanet.model.StatoProgetto;
import it.sabanet.model.entity.Assegnazione;
import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.persistence.criteria.Root;
import javax.persistence.criteria.Subquery;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ProgettoRepository extends JpaRepository<Progetto, String>, JpaSpecificationExecutor<Progetto> {
    List<Progetto> findByStato(StatoProgetto stato);

    @Query("SELECT a.progetto FROM Assegnazione a GROUP BY a.progetto HAVING COUNT(*)>:N")
    List<Progetto> findProgettiConPiuDiNDipendenti(@Param("N") int n);

    //Usa specification per filtrare stato,range di date,numero dipendenti che sono combinabili tra di loro
    //ProgettoSpecification
    //root entità da interrogare
    //query
    //builder crea le condizioni
    //nome dei campi della classe - NON DEL DB


    static Specification<Progetto> filtraStato(StatoProgetto stato){
        return (root, query, cb) ->
                (stato == null  ? cb.conjunction() : cb.equal(root.get("stato"),stato));
    }

    static Specification<Progetto> daDataInizio(LocalDate data){
        return ((root, query, cb) ->
                data == null ? cb.conjunction() : cb.greaterThanOrEqualTo(root.get("dataInizio"),data));
    }

    static Specification<Progetto> finoDataFine(LocalDate data){
        return ((root, query, cb) ->
                data == null ? cb.conjunction() : cb.lessThanOrEqualTo(root.get("dataFine"),data));
    }

    //Serve una subquery su Assegnazione per contare i dipendentii
    //Il conteggio in JPA restituisce Long
    static Specification<Progetto> numMinDipendenti(Integer n){
        return ((root, query, cb) -> {
            if (n == null) {
                return cb.conjunction();
            }

            Subquery<Long> subquery = query.subquery(Long.class);
            Root<Assegnazione> assegnazioneRoot = subquery.from(Assegnazione.class);
            subquery.select(cb.count(assegnazioneRoot.get("dipendente")))
                    .where(cb.equal(assegnazioneRoot.get("progetto"), root));

            return cb.greaterThanOrEqualTo(subquery, n.longValue());
        });

    }

    static Specification<Progetto> ProgettoSpecification(StatoProgetto stato, LocalDate dtInizio, LocalDate dtFine, Integer minDipendenti){
        return Specification.where(filtraStato(stato))
                .and(daDataInizio(dtInizio))
                .and(finoDataFine(dtFine))
                .and(numMinDipendenti(minDipendenti));
    }

    //aggiornamento generale del progetto
    @Modifying(clearAutomatically = true)
    @Query(value="UPDATE Progetto pro SET pro.nome = COALESCE(:nome, pro.nome), pro.descrizione = COALESCE(:descrizione, pro.descrizione)," +
            "pro.dataInizio = CASE WHEN :dataInizio IS NULL THEN pro.dataInizio ELSE :dataInizio END, " +
            "pro.dataFine = CASE WHEN :dataFine IS NULL THEN pro.dataFine ELSE :dataFine END, " +
            "pro.stato = CASE WHEN :stato IS NULL THEN pro.stato ELSE :stato END "+
            "WHERE pro.id =  :id")
    void aggiornaProgetto(@Param("nome") String nome, @Param("descrizione") String descrizione,
                            @Param("dataInizio") LocalDate dataInizio, @Param("dataFine") LocalDate dataFine,
                            @Param("stato") StatoProgetto stato, @Param("id") String id);

    //aggiornamento del solo stato
    @Modifying(clearAutomatically = true)
    @Query(value="UPDATE Progetto pro SET pro.stato = CASE WHEN :stato IS NULL THEN pro.stato ELSE :stato END "+
            "WHERE pro.id =  :id")
    void aggiornaStato(@Param("stato") StatoProgetto stato, @Param("id") String id);

    //progetti di un dipendente
    @Query(value = "SELECT p.* FROM progetti p " +
            "INNER JOIN assegnazioni a ON p.id = a.progetto_id " +
            "WHERE a.dipendente_id = :dipendenteId",
            nativeQuery = true)
    List<Progetto> findByDipendenteId(@Param("dipendenteId") String id);



}
