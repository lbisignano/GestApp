package it.sabanet.model.entity;

import it.sabanet.model.StatoProgetto;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name="progetti")
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder

public class Progetto {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(length = 36, updatable = false, nullable = false)
    @EqualsAndHashCode.Include
    @Setter(AccessLevel.NONE)
    private String id;

    private String nome;
    private String descrizione;

    @Column(name="data_inizio")
    private LocalDate dataInizio;

    @Column(name="data_fine")
    private LocalDate dataFine;

    @Enumerated(EnumType.STRING)
    private StatoProgetto stato;

    //cascade indica quali operazioni vengono fatte su assegnazione in base a ciò che viene fatto su progetto
    //orphanRemoval gestisce le entità orfane,con true indica che se su un progetto esistende viene rimossa
    //un assegnazione allora quando viene salvato JPA fa una delete su assegnazioni
    @OneToMany(mappedBy = "progetto", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @ToString.Exclude
    @Setter(AccessLevel.NONE)
    private List<Assegnazione> assegnazioni = new ArrayList<>();

    public void addAssegnazione(Assegnazione assegnazione) {
        this.assegnazioni.add(assegnazione);
        assegnazione.setProgetto(this);
    }

}