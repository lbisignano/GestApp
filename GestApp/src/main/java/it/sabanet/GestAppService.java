package it.sabanet;

import java.util.*;
import java.util.stream.Collectors;

public class GestAppService {
    private final List<Dipendente> dipendenti = new ArrayList<>();
    private final List<Progetto> progetti = new ArrayList<>();

    public GestAppService(){}

    public void aggiungiDipendente(Dipendente d){
        if(d != null || !dipendenti.contains(d)) {
            this.dipendenti.add(d);
        }
    }

    public void aggiungiProgetto(Progetto p){
        if(p!= null || !progetti.contains(p)){
            this.progetti.add(p);
        }
    }

    public void assegna(Dipendente d, Progetto p, Integer ore, String ruolo){
        if(p!=null || d!=null || dipendenti.stream().flatMap(dip -> dip.getAssegnazioni().stream()).noneMatch(a -> a.getDipendente().equals(d) && a.getProgetto().equals(p))){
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
        if(reparto != null || !reparto.isEmpty()){
            return new ArrayList<>();
        }
        return dipendenti.stream().
                filter(dip -> reparto.equals(dip.getReparto()))
                .collect(Collectors.toList());
    }

    public List<Progetto> getProgettiInCorso(){
        return progetti.stream().
                filter(pro -> pro.getStato() == StatoProgetto.IN_CORSO).
                collect(Collectors.toList());
    }

    public List<Dipendente> getDipendentiSenzaProgetti(){
        return dipendenti.stream().
                filter(d -> d.getAssegnazioni().isEmpty()).
                collect(Collectors.toList());
    }

    public Integer getTotaleOrePer(Dipendente d){
        if(d != null){
            return d.getAssegnazioni().stream()
                    .map(a -> a.getOreAllocate())
                    .filter(ore -> ore != null && ore >= 0)
                    .mapToInt(ore -> ore)
                    .sum();
        }
        return 0;
    }

    public Progetto getProgettoConPiuOre() {
        return dipendenti.stream()
                .flatMap(d -> d.getAssegnazioni().stream())
                .collect(Collectors.groupingBy(
                        Assegnazione::getProgetto,
                        Collectors.summingInt(a -> a.getOreAllocate() != null ? a.getOreAllocate() : 0)
                ))
                .entrySet().stream()
                .max(Comparator.comparingInt(entry -> entry.getValue()))
                .map(map -> map.getKey())
                .orElse(null);
    }


    public void stampaReport(){
       dipendenti.stream()
               .flatMap(d -> d.getAssegnazioni().stream())
               .filter(a -> a.getProgetto().getStato().equals(StatoProgetto.IN_CORSO))
               .collect(Collectors.groupingBy(a -> a.getProgetto()))
               .forEach((progetto, assegnazioni) ->{
                           System.out.println("Nome progetto: "+progetto.getNome()+ ", data inizio: "+progetto.getDataInizio());

                           assegnazioni.forEach( a ->
                                   System.out.println("Nome: "+a.getDipendente().getNome()+", Cognome: "+a.getDipendente().getCognome()+", Reparto: "+a.getDipendente().getReparto()+", Ruolo: "+a.getDipendente().getRuolo()+", Ore assegnate: "+a.getOreAllocate())
                           );

               });
    }
}
