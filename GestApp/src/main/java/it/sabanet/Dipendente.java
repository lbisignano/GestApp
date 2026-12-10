package it.sabanet;

import lombok.*;
import lombok.experimental.SuperBuilder;
import java.util.ArrayList;
import java.util.List;

@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Setter
@Getter
@SuperBuilder
public class Dipendente extends Persona implements Assegnabile{
    private String ruolo;
    private String reparto;
    @Builder.Default
    @Setter(AccessLevel.NONE) @ToString.Exclude private List<Assegnazione> assegnazioni = new ArrayList<>();


    public void addAssegnazioni(Assegnazione assegnazione) {
        this.assegnazioni.add(assegnazione);
    }

}
