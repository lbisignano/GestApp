package it.sabanet.model.entity;

import it.sabanet.model.Assegnabile;
import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="dipendenti")
@AllArgsConstructor
@NoArgsConstructor
@ToString(callSuper = true)
@Setter
@Getter
@SuperBuilder
public class Dipendente extends Persona implements Assegnabile {
    private String ruolo;
    private String reparto;

    @Builder.Default
    @Setter(AccessLevel.NONE)
    @ToString.Exclude
    @OneToMany(mappedBy = "dipendente")
    private List<Assegnazione> assegnazioni = new ArrayList<>();


    public void addAssegnazioni(Assegnazione assegnazione) {
        this.assegnazioni.add(assegnazione);
    }

}