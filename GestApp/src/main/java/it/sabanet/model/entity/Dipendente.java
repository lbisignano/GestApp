package it.sabanet.model.entity;

import it.sabanet.model.Assegnabile;
import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.*;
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

    @OneToMany(mappedBy = "dipendente", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @ToString.Exclude
    @Setter(AccessLevel.NONE)
    private List<Assegnazione> assegnazioni = new ArrayList<>();

    public void addAssegnazione(Assegnazione assegnazione) {
        this.assegnazioni.add(assegnazione);
    }

}