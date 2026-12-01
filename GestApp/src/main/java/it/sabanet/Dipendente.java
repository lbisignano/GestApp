package it.sabanet;

import java.util.List;

public class Dipendente extends Persona implements Assegnabile{
    private String ruolo;
    private String reparto;

    public Dipendente(String id, String nome, String cognome, String email, String ruolo, String reparto){
        super(id, nome, cognome, email);
        this.ruolo = ruolo;
        this.reparto = reparto;
    }

    //Da implementare
    public List<Assegnazione> getAssegnazioni(){
        List<Assegnazione> assegnazioni;

        return java.util.Collections.emptyList();
    }
}
