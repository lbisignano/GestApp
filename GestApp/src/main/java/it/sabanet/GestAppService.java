package it.sabanet;

import it.sabanet.exception.AssegnazioneNonValidaException;
import it.sabanet.exception.ProgettoNotFoundException;
import it.sabanet.exception.DipendenteNotFoundException;
import it.sabanet.model.StatoProgetto;
import it.sabanet.model.entity.Assegnazione;
import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
public class GestAppService {
    private final List<Dipendente> dipendenti = new ArrayList<>();
    private final List<Progetto> progetti = new ArrayList<>();

    public GestAppService(){}

    public void aggiungiDipendente(Dipendente d){
        if(d == null) {
            throw new IllegalArgumentException("Il dipendente non può essere nullo.");
        } else if(dipendenti.contains(d)){
            log.warn("Il dipendente è stato già inserito.");
        } else{
            this.dipendenti.add(d);
            log.info("Aggiunto dipendente con id {}",d.getId());
        }
    }

    public void aggiungiProgetto(Progetto p){
        if(p == null) {
            throw new IllegalArgumentException("Il progetto non può essere nullo.");
        } else if(progetti.contains(p)){
            log.warn("Il progetto è stato già inserito.");
        } else{
            this.progetti.add(p);
            log.info("Aggiunto progetto con id {}",p.getId());
        }
    }

    public void assegna(Dipendente d, Progetto p, Integer ore, String ruolo) throws AssegnazioneNonValidaException {
        if(d==null){
            throw new IllegalArgumentException("Il dipendente non può essere nullo.");
        }

        if(p==null){
            throw new IllegalArgumentException("Il progetto non può essere nullo.");
        }

        if(!dipendenti.contains(d)){
            throw new DipendenteNotFoundException("Dipendente non trovato.");
        }

        if(!progetti.contains(p)){
            throw new ProgettoNotFoundException("Progetto non trovato.");
        }

        if(p.getStato() == StatoProgetto.ANNULLATO || p.getStato() == StatoProgetto.COMPLETATO){
            throw new AssegnazioneNonValidaException("Il progetto non è più in sviluppo.");
        }

        if(d.getAssegnazioni().stream().noneMatch(a -> a.getProgetto().equals(p))){
            if(ore == null){
                log.warn("Non è stato inserito un numero di ore assegnate al dipendente.");
                ore = 0;
            } else if(ore < 0){
                log.warn("Il numero di ore inserito è minore di 0.");
                ore = 0;
            }

            if(ruolo == null || ruolo.isEmpty()){
                log.warn("Non è stato inserito il ruolo del dipendente nel progetto.");
            }

            Assegnazione a = Assegnazione.builder()
                    .dipendente(d)
                    .progetto(p)
                    .oreAllocate(ore)
                    .ruoloNelProgetto(ruolo)
                    .build();
            d.addAssegnazioni(a);
            log.info("Assegnato il progetto {} al dipendente {}", p.getId(), d.getId());
        } else{
            String id = d.getAssegnazioni().stream().filter(a -> a.getProgetto().equals(p)).findFirst().get().getId();
            throw new AssegnazioneNonValidaException("Il dipendente è già assegnato al progetto, con id assegnazione",id);
        }
    }


    public List<Dipendente> getDipendenti(){
        return dipendenti;
    }

    public List<Progetto> getProgetti(){
        return progetti;
    }

    public List<Dipendente> getDipendentiPerReparto(String reparto){
        if(reparto == null || reparto.isEmpty()){
            throw new IllegalArgumentException("Il reparto non può essere vuoto.");
        }
        List<Dipendente> dipendenteList = dipendenti.stream().
                filter(dip -> reparto.equals(dip.getReparto()))
                .collect(Collectors.toList());
        log.info("La ricerca di dipendenti del reparto {} ha prodotto {} risultati",reparto, dipendenteList.size());
        return dipendenteList;
    }

    public List<Progetto> getProgettiInCorso(){
        List<Progetto> listPro = progetti.stream().
                filter(pro -> pro.getStato() == StatoProgetto.IN_CORSO).
                collect(Collectors.toList());
        log.info("La ricerca di progetti in corso ha prodotto {} risultati", listPro.size());
        return listPro;
    }

    public List<Dipendente> getDipendentiSenzaProgetti(){
        List<Dipendente> listDip = dipendenti.stream().
                filter(d -> d.getAssegnazioni().isEmpty()).
                collect(Collectors.toList());
        log.info("La ricerca di dipendenti senza progetti assegnati ha prodotto {} risultati.", listDip.size());
        return listDip;
    }

    public Integer getTotaleOrePer(Dipendente d){
        if(d == null){
            throw new IllegalArgumentException("Il dipendente non può essere nullo.");
        }
        if(!dipendenti.contains(d)){
            throw new DipendenteNotFoundException("Dipendente non presente");
        }
        Integer totale = d.getAssegnazioni().stream()
                .map(a -> a.getOreAllocate())
                .filter(ore -> ore != null && ore >= 0)
                .mapToInt(ore -> ore)
                .sum();
        log.info("Numero di ore totale assegnate al dipendente {} : {}", d.getId(), totale);
        return totale;
    }

    public Progetto getProgettoConPiuOre(){
        Progetto pro = dipendenti.stream()
                .flatMap(d -> d.getAssegnazioni().stream())
                .collect(Collectors.groupingBy(
                        Assegnazione::getProgetto,
                        Collectors.summingInt(a -> a.getOreAllocate() != null ? a.getOreAllocate() : 0)
                ))
                .entrySet().stream()
                .max(Comparator.comparingInt(entry -> entry.getValue()))
                .map(map -> map.getKey())
                .orElse(null);
        if(pro == null){
            log.info("Ricerca del progetto con più ore non ha prodotto risultati");
        } else{
            log.info("Progetto con più ore assegnate individuato: {}",pro.getId());
        }
        return pro;
    }

    public void stampaReport(){
        dipendenti.stream()
                .flatMap(d -> d.getAssegnazioni().stream())
                .filter(a -> a.getProgetto().getStato() == StatoProgetto.IN_CORSO)
                .collect(Collectors.groupingBy(a -> a.getProgetto()))
                .forEach((progetto, assegnazioni) ->{
                    System.out.println("Nome progetto: "+progetto.getNome()+ ", data inizio: "+progetto.getDataInizio());

                    assegnazioni.forEach( a ->
                            System.out.println("Nome: "+a.getDipendente().getNome()+", Cognome: "+a.getDipendente().getCognome()+", Reparto: "+a.getDipendente().getReparto()+", Ruolo: "+a.getDipendente().getRuolo()+", Ore assegnate: "+a.getOreAllocate())
                    );

                });
    }

    public Dipendente getDipendenteById(String id){
        if(id==null || id.isEmpty()){
            throw new IllegalArgumentException("L'id del dipendente non può essere vuoto.");
        }
        Dipendente dip = dipendenti.stream().filter(d -> d.getId().equals(id)).findFirst().orElseThrow(()->new DipendenteNotFoundException("L'id non corrisponde a nessun dipendente."));
        log.info("La ricerca ha individuato il dipendente con id {}", dip.getId());
        return dip;
    }

    public Progetto getProgettobyId(String id){
        if(id==null || id.isEmpty()){
            throw new IllegalArgumentException("L'id del progetto non può essere vuoto.");
        }
        Progetto pro = progetti.stream().filter(p->p.getId().equals(id)).findFirst().orElseThrow(()->new ProgettoNotFoundException("L'id non corrisponde a nessun progetto."));
        log.info("La ricerca ha individuato il progetto con id {}",pro.getId());
        return pro;
    }
}