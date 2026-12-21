package it.sabanet.model.entity;

import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(name="assegnazioni")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = {"dipendente", "progetto"})
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class Assegnazione {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(length = 36, updatable = false, nullable = false)
    @EqualsAndHashCode.Include
    @Setter(AccessLevel.NONE)
    private String id;

    /*
    Il tipo di fetch è stato scelto lazy perchè se fosse eager nel momento in cui creo un Dipendente crea anche le
    tabelle collegate conseguendo in spreco di tempo.
    Infatti, non è detto che un dipendente o progetto vengano assegnate e potrebbero essere usate le loro funzioni
    del service.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="dipendente_id")
    private Dipendente dipendente;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "progetto_id")
    private Progetto progetto;

    @Column(name ="ore_allocate")
    private Integer oreAllocate;

    @Column(name ="ruolo_nel_progetto")
    private String ruoloNelProgetto;

}