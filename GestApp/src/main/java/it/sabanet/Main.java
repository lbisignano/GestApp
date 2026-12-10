package it.sabanet;

import java.time.LocalDate;

import static it.sabanet.StatoProgetto.*;

public class Main {
    public static void main(String[] args) {
        Dipendente dip = new Dipendente("Leonardo", "Bisignano", "l.bisignano@sabanet.it", "tirocinante", "sviluppo");
        Dipendente dip3 = new Dipendente("Pippo", "Pluto", "pippo@sabanet.it", "Team leader sviluppo", "sviluppo");
        Dipendente dip1 = new Dipendente("Antonio", "Bisignano", "l.bisignano@sabanet.it", "tirocinante", "testing");
        Dipendente dip2 = new Dipendente("Paolo", "Rossi", "p.rossi@gmail.com", "consulente", "consulenza");

        Progetto pro = new Progetto.Builder().nome("GestApp").dataInizio(LocalDate.of(2016,11,29)).stato(IN_CORSO).build();
        Progetto pro1 = new Progetto.Builder().nome("Saba").dataInizio(LocalDate.of(2020,2,13)).stato(ANNULLATO).build();
        Progetto pro2 = new Progetto.Builder().nome("Net").dataInizio(LocalDate.of(2019,4,5)).stato(IN_ATTESA).build();
        Progetto pro3 = new Progetto.Builder().nome("Recon").dataInizio(LocalDate.of(2023,5,1)).stato(IN_CORSO).build();

        GestAppService gest = new GestAppService();

        gest.aggiungiDipendente(dip);
        gest.aggiungiDipendente(dip1);
        gest.aggiungiDipendente(dip3);
        gest.aggiungiDipendente(dip2);
        gest.aggiungiProgetto(pro);
        gest.aggiungiProgetto(pro1);
        gest.aggiungiProgetto(pro2);
        gest.aggiungiProgetto(pro3);

        gest.assegna(dip, pro, 20, "sviluppatore");
        gest.assegna(dip,pro3, 1, "collaudo");
        gest.assegna(dip1, pro, 8, "tester");
        gest.assegna(dip3, pro3, 15, "sviluppatore");

        System.out.println("Dipendenti reparto testing");
        for(Dipendente d : gest.getDipendentiPerReparto("testing")){
            System.out.print(d.getNome()+" ");
            System.out.print(d.getCognome()+" ");
            System.out.print(d.getEmail()+" ");
            System.out.print(d.getRuolo()+" ");
            System.out.println(d.getReparto()+" ");
        }
        System.out.println();

        System.out.println("Progetti in corso");
        for(Progetto p: gest.getProgettiInCorso()){
            System.out.print(p.getNome()+" ");
            System.out.print(p.getDataInizio()+" ");
            System.out.println(p.getStato()+" ");
        }

        System.out.println();

        System.out.println("Dipendenti senza progetti");
        for(Dipendente d : gest.getDipendentiSenzaProgetti()){
            System.out.print(d.getNome()+" ");
            System.out.print(d.getCognome()+" ");
            System.out.print(d.getEmail()+" ");
            System.out.print(d.getRuolo()+" ");
            System.out.println(d.getReparto()+" ");
        }
        System.out.println();

        System.out.println("Totale ore per dipendente1: "+gest.getTotaleOrePer(dip));
        System.out.println();

        System.out.println("Progetto con più ore");
        Progetto maxp = gest.getProgettoConPiuOre();
        System.out.print(maxp.getNome()+" ");
        System.out.print(maxp.getDataInizio()+" ");
        System.out.println(maxp.getStato()+" ");


        gest.stampaReport();

    }

}