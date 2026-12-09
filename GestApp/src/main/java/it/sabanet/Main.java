package it.sabanet;


import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.Scanner;

import static it.sabanet.StatoProgetto.*;

@Slf4j
public class Main {
    public static void main(String[] args) {
        //Creazione di una serie di dipendenti
        Dipendente dip = new Dipendente("Leonardo", "Bisignano", "l.bisignano@sabanet.it", "tirocinante", "sviluppo");
        Dipendente dip1 = new Dipendente("Antonio", "Bisignano", "l.bisignano@sabanet.it", "tirocinante", "testing");
        Dipendente dip2 = new Dipendente("Paolo", "Rossi", "p.rossi@gmail.com", "consulente", "consulenza");
        Dipendente dip3 = new Dipendente("Pippo", "Pluto", "pippo@sabanet.it", "Team leader sviluppo", "sviluppo");

        //Creazione di una serie di progetti
        Progetto pro = Progetto.builder("GestApp", LocalDate.of(2026, 11, 30), IN_CORSO).build();
        Progetto pro1 = Progetto.builder("Saba", LocalDate.of(2026, 06, 22), ANNULLATO).build();
        Progetto pro2 = Progetto.builder("Net", LocalDate.of(2026, 10, 14), IN_ATTESA).build();
        Progetto pro3 = Progetto.builder("Recon", LocalDate.of(2026, 02, 17), IN_CORSO).descrizione("Ricognizione OSINT Eni").build();
        Progetto pro4 = Progetto.builder("GestApp", LocalDate.of(2026, 11, 30), IN_CORSO).build();

        //Creazione oggetto di servizio
        GestAppService service = new GestAppService();

        // Test dipendente nullo
        try {
            service.aggiungiDipendente(null);
        } catch (IllegalArgumentException e) {
            log.error("Errore di argomento: {}", e.getMessage());
        }

        // Aggiunta dipendenti validi
        try {
            service.aggiungiDipendente(dip);
            service.aggiungiDipendente(dip1);
            service.aggiungiDipendente(dip3);
            service.aggiungiDipendente(dip2);
        } catch (IllegalArgumentException e) {
            log.error("Errore di argomento: {}", e.getMessage());
        }


        //Aggiunta di progetti alla relativa lista
        try{
            service.aggiungiProgetto(pro);
            service.aggiungiProgetto(pro1);
            service.aggiungiProgetto(pro2);
            service.aggiungiProgetto(pro3);
        } catch(IllegalArgumentException e){
            log.error("Errore di argomento {}",e.getMessage());
        }

        //Assegnazioni - da fare con try catch a causa di eccezione checked
        try{
            service.assegna(dip, pro, 20, "sviluppatore");
            service.assegna(dip,pro3, 1, "collaudo");
            service.assegna(dip1, pro, 8, "tester");
            service.assegna(dip3, pro, 64, "sviluppatore");
            service.assegna(dip3, pro, 64, "sviluppatore");
        } catch (AssegnazioneNonValidaException | DipendenteNotFoundException | ProgettoNotFoundException | IllegalArgumentException e) {
            log.error("Assegnazione non effetuata perchè:{}",e.getMessage());
        }


        System.out.println("---------------------------------------------------------");
        System.out.println("Dipendenti reparto testing");
        try {
            for (Dipendente d : service.getDipendentiPerReparto("testing")) {
                System.out.println(d);
            }
        } catch (IllegalArgumentException e) {
            log.error("Parametro di ricerca non valido: {}", e.getMessage());
        }
        System.out.println();

        System.out.println("---------------------------------------------------------");
        System.out.println("Progetti in corso");
        for(Progetto p: service.getProgettiInCorso()){
            System.out.print(p.getNome()+" ");
            System.out.print(p.getData_inizio()+" ");
            System.out.println(p.getStato()+" ");
        }

        System.out.println();

        System.out.println("---------------------------------------------------------");
        System.out.println("Dipendenti senza progetti");
        for(Dipendente d : service.getDipendentiSenzaProgetti()){
            System.out.print(d.getNome()+" ");
            System.out.print(d.getCognome()+" ");
            System.out.print(d.getEmail()+" ");
            System.out.print(d.getRuolo()+" ");
            System.out.println(d.getReparto()+" ");
        }
        System.out.println();

        System.out.println("---------------------------------------------------------");
        try{
            System.out.println("Totale ore per dipendente1: "+service.getTotaleOrePer(dip));
        } catch (DipendenteNotFoundException | IllegalArgumentException e){
            log.error("Totale ore non disponibile perché: {}",e.getMessage());
        }
        System.out.println();

        System.out.println("---------------------------------------------------------");
        System.out.println("Progetto con più ore");
        Progetto maxp = service.getProgettoConPiuOre();
        System.out.print(maxp.getNome()+" ");
        System.out.print(maxp.getData_inizio()+" ");
        System.out.println(maxp.getStato()+" ");

        System.out.println("---------------------------------------------------------");
        service.stampaReport();

        System.out.println("---------------------------------------------------------");
        Scanner s = new Scanner(System.in);
        try{
            System.out.println("Inserisci l'id del dipendente da cercare:");
            String id_dip = s.nextLine();
            System.out.println(service.getDipendenteById(id_dip));
        } catch (DipendenteNotFoundException | IllegalArgumentException e){
            log.error("La ricerca non è andata a buon fine perché: {}",e.getMessage());
        }

        try{
            System.out.println("---------------------------------------------------------");
            System.out.println("Inserisci l'id del progetto da cercare:");
            String id_pro = s.nextLine();
            System.out.println(service.getProgettobyId(id_pro));
        } catch (IllegalArgumentException | ProgettoNotFoundException e){
            log.error("La ricerca non è andata a buon fine perché: {}",e.getMessage());
        }

    }

}