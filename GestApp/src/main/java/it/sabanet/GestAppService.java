package it.sabanet;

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

        if(p.getStato().equals(StatoProgetto.ANNULLATO) || p.getStato().equals(StatoProgetto.COMPLETATO)){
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

            Assegnazione a = new Assegnazione(d,p,ore,ruolo);
            d.addAssegnazioni(a);
            log.info("Assegnato il progetto {} al dipendente {}", p.getId(), d.getId());
        } else{
            String id = d.getAssegnazioni().stream().filter(a -> a.getProgetto().equals(p)).findFirst().get().getProgetto().getId();
            throw new AssegnazioneNonValidaException("Il dipendente è già assegnato al progetto, con id ",id);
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
        List<Dipendente> dipendenteList = dipendenti.stream().filter(dip -> Objects.equals(dip.getReparto(), reparto)).collect(Collectors.toList());
        log.info("La ricerca di dipendenti del reparto {} ha prodotto {} risultati",reparto, dipendenteList.size());
        return dipendenteList;
    }

    public List<Progetto> getProgettiInCorso(){
        List<Progetto> listPro = progetti.stream().filter(pro -> pro.getStato() == StatoProgetto.IN_CORSO).collect(Collectors.toList());
        log.info("La ricerca di progetti in corso ha prodotto {} risultati", listPro.size());
        return listPro;
    }

    public List<Dipendente> getDipendentiSenzaProgetti(){
        List<Dipendente> listDip = dipendenti.stream().filter(d -> d.getAssegnazioni().isEmpty()).collect(Collectors.toList());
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
        log.info("Ricerca del numero di ore totale assegnate al dipendente è andata a buon fine");
        return d.getAssegnazioni().stream().mapToInt(a->a.getOre_allocate()).sum();
    }

    public Progetto getProgettoConPiuOre(){
        Progetto pro = dipendenti.stream().flatMap(d -> d.getAssegnazioni().stream()).collect(Collectors.groupingBy(Assegnazione::getProgetto, Collectors.summingInt(Assegnazione::getOre_allocate)))
                .entrySet().stream().max(Comparator.comparingInt(entry -> entry.getValue())).map(Map.Entry::getKey).orElse(null);
        if(pro == null){
            log.info("Ricerca del progetto con più ore non ha prodotto risultati");
        } else{
            log.info("Ricerca del progetto con più ore ha prodotto un risultato");
        }
        return pro;
    }

    public void stampaReport(){
        List<Assegnazione> strass = dipendenti.stream().flatMap(d -> d.getAssegnazioni().stream()).collect(Collectors.toList());
        progetti.stream().filter(p ->  p.getStato().equals(StatoProgetto.IN_CORSO)).forEach(progetto ->
        {
            System.out.println("Nome progetto: "+progetto.getNome()+ ", data inizio: "+progetto.getData_inizio());
            List<Assegnazione> assegnazioniProgetto = strass.stream().filter(assegnazione -> assegnazione.getProgetto().equals(progetto)).collect(Collectors.toList());
            for(Assegnazione a : assegnazioniProgetto){
                Dipendente dip = a.getDipendente();
                System.out.println("Nome: "+dip.getNome()+", Cognome: "+dip.getCognome()+", Reparto: "+dip.getReparto()+", Ruolo: "+dip.getRuolo()+", Ore assegnate: "+a.getOre_allocate());
            }
            System.out.println();
        });
    }

    public Dipendente getDipendenteById(String id){
        if(id==null || id.isEmpty()){
            throw new IllegalArgumentException("L'id deve essere valorizzato");
        }
        Dipendente dip = dipendenti.stream().filter(d -> d.getId().equals(id)).findFirst().orElseThrow(()->new DipendenteNotFoundException("Dipendente non trovato."));
        log.info("La ricerca del dipendente sulla base del suo id è andata a buon fine");
        return dip;
    }

    public Progetto getProgettobyId(String id){
        if(id==null || id.isEmpty()){
            throw new IllegalArgumentException("L'id deve essere valorizzato");
        }
        Progetto pro = progetti.stream().filter(p->p.getId().equals(id)).findFirst().orElseThrow(()->new ProgettoNotFoundException("Progetto non trovato."));
        log.info("La ricerca del progetto sulla base del suo id è andata a buon fine");
        return pro;
    }
}