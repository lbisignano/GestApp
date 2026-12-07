package it.sabanet;

import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Setter
@Getter
public class Dipendente extends Persona implements Assegnabile{
    private String ruolo;
    private String reparto;
    @Setter(AccessLevel.NONE) @ToString.Exclude private List<Assegnazione> assegnazioni = new ArrayList<>();

    public Dipendente(String nome, String cognome, String email, String ruolo, String reparto){
        super(nome, cognome, email);
        this.ruolo = ruolo;
        this.reparto = reparto;
    }

    public void addAssegnazioni(Assegnazione assegnazione) {
        this.assegnazioni.add(assegnazione);
    }

}
