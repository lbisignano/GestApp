package it.sabanet;


import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.Scanner;

import static it.sabanet.StatoProgetto.*;

@Slf4j
public class Main {
    public static void main(String[] args) {
        //Creazione di una serie di dipendenti

        Dipendente dip = Dipendente.builder()
                .nome("Leonardo")
                .cognome("Bisignano")
                .email("l.bisignano@sabanet.it")
                .ruolo("stagista")
                .build();

        Dipendente dip1 = Dipendente.builder()
                .nome("Pippo")
                .cognome("Pluto")
                .email("p.pluto@sabanet.it")
                .ruolo("programmatore")
                .build();

        Dipendente dip2 = Dipendente.builder()
                .nome("Leonardo")
                .cognome("Rossi")
                .build();

        Dipendente dip3 = Dipendente.builder()
                .email("antonio2003@gmail.com")
                .ruolo("consulente")
                .reparto("consulenza")
                .build();


        //Creazione di una serie di progetti
        Progetto pro = Progetto.builder().
                nome("GestApp").
                dataInizio(LocalDate.of(2016,11,29)).
                stato(IN_CORSO).build();
        Progetto pro1 = Progetto.builder().
                nome("Saba").
                dataInizio(LocalDate.of(2020,2,13)).
                stato(ANNULLATO).build();
        Progetto pro2 = Progetto.builder().
                nome("Net").
                dataInizio(LocalDate.of(2019,4,5)).
                stato(IN_ATTESA).build();
        Progetto pro3 = Progetto.builder().
                nome("Recon").
                dataInizio(LocalDate.of(2023,5,1)).
                stato(IN_CORSO).build();
        Progetto pro4 = Progetto.builder().
                descrizione("Software ERP per vigilanza").
                nome("EasyPlan").
                dataInizio(LocalDate.of(1999,3,15)).
                stato(IN_CORSO).build();

        //Creazione oggetto di servizio
        GestAppService service = new GestAppService();

        // Test dipendente nullo
        try {
            service.aggiungiDipendente(null);
        } catch (IllegalArgumentException e) {
            log.error("Errore nell'inserimento: ", e);
        }

        // Aggiunta dipendenti validi
        try {
            service.aggiungiDipendente(dip);
            service.aggiungiDipendente(dip1);
            service.aggiungiDipendente(dip3);
            service.aggiungiDipendente(dip2);
        } catch (IllegalArgumentException e) {
            log.error("Errore nell'inserimento: ", e);
        }


        //Aggiunta di progetti alla relativa lista
        try{
            service.aggiungiProgetto(pro);
            service.aggiungiProgetto(pro1);
            service.aggiungiProgetto(pro2);
            service.aggiungiProgetto(pro3);
        } catch(IllegalArgumentException e){
            log.error("Errore nell'inserimento ",e);
        }

        //Assegnazioni - da fare con try catch a causa di eccezione checked
        try{
            service.assegna(dip, pro, 20, "sviluppatore");
        } catch (AssegnazioneNonValidaException | DipendenteNotFoundException | ProgettoNotFoundException | IllegalArgumentException e) {
            log.error("Assegnazione non effetuata perchè:{}",e);
        }
        try{
            service.assegna(dip,pro3, 1, "");
        } catch (AssegnazioneNonValidaException | DipendenteNotFoundException | ProgettoNotFoundException | IllegalArgumentException e) {
            log.error("Assegnazione non effettuata perchè: ",e);
        }
        try{
            service.assegna(dip1, pro, 8, "tester");
        } catch (AssegnazioneNonValidaException | DipendenteNotFoundException | ProgettoNotFoundException | IllegalArgumentException e) {
            log.error("Assegnazione non effetuata perchè: ",e);
        }
        try{
            service.assegna(dip3, pro, -8, "sviluppatore");
        } catch (AssegnazioneNonValidaException | DipendenteNotFoundException | ProgettoNotFoundException | IllegalArgumentException e) {
            log.error("Assegnazione non effetuata perchè: ",e);
        }
        try{
            service.assegna(dip3, pro, 64, "sviluppatore");
        } catch (AssegnazioneNonValidaException | DipendenteNotFoundException | ProgettoNotFoundException | IllegalArgumentException e) {
            log.error("Assegnazione non effetuata perchè: ",e);
        }


        System.out.println("---------------------------------------------------------");
        System.out.println("Dipendenti reparto testing");
        try {
            for (Dipendente d : service.getDipendentiPerReparto("")) {
                System.out.println(d);
            }
        } catch (IllegalArgumentException e) {
            log.error("Parametro di ricerca non valido: ", e);
        }
        System.out.println();

        System.out.println("---------------------------------------------------------");
        System.out.println("Progetti in corso");
        for(Progetto p: service.getProgettiInCorso()){
            System.out.print(p.getNome()+" ");
            System.out.print(p.getDataInizio()+" ");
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
        if(maxp != null){
            System.out.print(maxp.getNome()+" ");
            System.out.print(maxp.getDataInizio()+" ");
            System.out.println(maxp.getStato()+" ");
        }


        System.out.println("---------------------------------------------------------");
        service.stampaReport();

        System.out.println("---------------------------------------------------------");
        Scanner s = new Scanner(System.in);
        try{
            System.out.println("Inserisci l'id del dipendente da cercare:");
            String id_dip = s.nextLine();
            System.out.println(service.getDipendenteById(id_dip));
        } catch (DipendenteNotFoundException | IllegalArgumentException e){
            log.error("La ricerca del dipendente non è andata a buon fine perché: ",e);
        }

        try{
            System.out.println("---------------------------------------------------------");
            System.out.println("Inserisci l'id del progetto da cercare:");
            String id_pro = s.nextLine();
            System.out.println(service.getProgettobyId(id_pro));
        } catch (IllegalArgumentException | ProgettoNotFoundException e){
            log.error("La ricerca del progetto non è andata a buon fine perché: ",e);
        }

    }

}