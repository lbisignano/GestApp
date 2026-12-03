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
        }
    }

    public void aggiungiProgetto(Progetto p){
        if(p!= null){
            this.progetti.add(p);
        }
    }

    public void assegna(Dipendente d, Progetto p, int ore, String ruolo){
        if(p!=null && d!=null){
            Assegnazione a = new Assegnazione(d, p, ore, ruolo);
            d.addAssegnazioni(a);
        }
    }

    public List<Dipendente> getDipendenti(){
        return dipendenti;
    }

    public List<Progetto> getProgetti(){
        return progetti;
    }

    public List<Dipendente> getDipendentiPerReparto(String reparto){
        return dipendenti.stream().filter(dip -> Objects.equals(dip.getReparto(), reparto)).collect(Collectors.toList());
    }

    public List<Progetto> getProgettiInCorso(){
        return progetti.stream().filter(pro -> pro.getStato() == StatoProgetto.IN_CORSO).collect(Collectors.toList());
    }

    public List<Dipendente> getDipendentiSenzaProgetti(){
        return dipendenti.stream().filter(d -> d.getAssegnazioni().isEmpty()).collect(Collectors.toList());
    }

    public Integer getTotaleOrePer(Dipendente d){
        return d.getAssegnazioni().stream().mapToInt(p->p.getOre_allocate()).sum();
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
}
