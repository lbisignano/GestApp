package it.sabanet;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Dipendente extends Persona implements Assegnabile{
    private String ruolo;
    private String reparto;
    private List<Assegnazione> assegnazioni = new ArrayList<>();

    public Dipendente(String nome, String cognome, String email, String ruolo, String reparto){
        super(UUID.randomUUID().toString(), nome, cognome, email);
        this.ruolo = ruolo;
        this.reparto = reparto;
    }

    public void setRuolo(String ruolo) {
        if(ruolo!=null){
            this.ruolo = ruolo;
        } else{
            System.out.println("Non hai inserito il ruolo");
        }

    }

    public void setReparto(String reparto) {
        if(reparto!=null){
            this.reparto = reparto;
        } else{
            System.out.println("Non hai inserito il reparto");
        }

    }

    public String getRuolo() {
        return ruolo;
    }

    public String getReparto() {
        return reparto;
    }

    public void addAssegnazioni(Assegnazione assegnazione) {
        this.assegnazioni.add(assegnazione);
    }

    public List<Assegnazione> getAssegnazioni(){
        return assegnazioni;
    }

}
