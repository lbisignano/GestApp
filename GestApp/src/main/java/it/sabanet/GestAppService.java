package it.sabanet;

import java.util.*;
import java.util.stream.Collectors;

public class GestAppService {
    private final List<Dipendente> dipendenti = new ArrayList<>();
    private final List<Progetto> progetti = new ArrayList<>();

    public GestAppService(){}

    public void aggiungiDipendente(Dipendente d){
        if(d != null) {
            this.dipendenti.add(d);
        } else throw new IllegalArgumentException("Il dipendente non può essere nullo.");
    }

    public void aggiungiProgetto(Progetto p){
        if(p!= null){
            this.progetti.add(p);
        } else throw new IllegalArgumentException("Il progetto non può essere nullo.");
    }

    public void assegna(Dipendente d, Progetto p, Integer ore, String ruolo) throws AssegnazioneNonValidaException {
        if(d==null){throw new IllegalArgumentException("Il dipendente non può essere nullo.");}
        if(p==null){throw new IllegalArgumentException("Il progetto non può essere nullo.");}
        if(!dipendenti.contains(d)){throw new DipendenteNotFoundException("Dipendente non trovato.");}
        if(!progetti.contains(p)){throw new ProgettoNotFoundException("Progetto non trovato.");}
        if(p.getStato().equals(StatoProgetto.ANNULLATO) || p.getStato().equals(StatoProgetto.COMPLETATO)){ throw new AssegnazioneNonValidaException("Il progetto non è più in sviluppo.");}
        if(d.getAssegnazioni().stream().noneMatch(a -> a.getProgetto().equals(p))){
            Assegnazione a = new Assegnazione(d,p,ore,ruolo);
            d.addAssegnazioni(a);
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
        if(reparto == null || reparto.isEmpty()){throw new IllegalArgumentException("Il reparto non può essere vuoto.");}
        return dipendenti.stream().filter(dip -> Objects.equals(dip.getReparto(), reparto)).collect(Collectors.toList());
    }

    public List<Progetto> getProgettiInCorso(){
        return progetti.stream().filter(pro -> pro.getStato() == StatoProgetto.IN_CORSO).collect(Collectors.toList());
    }

    public List<Dipendente> getDipendentiSenzaProgetti(){
        return dipendenti.stream().filter(d -> d.getAssegnazioni().isEmpty()).collect(Collectors.toList());
    }

    public Integer getTotaleOrePer(Dipendente d){
        if(d == null){throw new IllegalArgumentException("Il dipendente non può essere nullo.");}
        if(!dipendenti.contains(d)){throw new DipendenteNotFoundException("Dipendente non presente");}
        return d.getAssegnazioni().stream().mapToInt(a->a.getOre_allocate()).sum();
    }

    public Progetto getProgettoConPiuOre(){
        return dipendenti.stream().flatMap(d -> d.getAssegnazioni().stream()).collect(Collectors.groupingBy(Assegnazione::getProgetto, Collectors.summingInt(Assegnazione::getOre_allocate)))
                .entrySet().stream().max(Comparator.comparingInt(entry -> entry.getValue())).map(Map.Entry::getKey).orElse(null);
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
        if(id==null || id.isEmpty()){throw new IllegalArgumentException("L'id deve essere valorizzato");}
        return dipendenti.stream().filter(d -> d.getId().equals(id)).findFirst().orElseThrow(()->new DipendenteNotFoundException("Dipendente non trovato."));
    }

    public Progetto getProgettobyId(String id){
        if(id==null || id.isEmpty()){throw new IllegalArgumentException("L'id deve essere valorizzato");}
        return progetti.stream().filter(p->p.getId().equals(id)).findFirst().orElseThrow(()->new ProgettoNotFoundException("Progetto non trovato."));
    }
}
