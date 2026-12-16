package it.sabanet.model.entity;

import it.sabanet.model.StatoProgetto;
import lombok.*;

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
    @EqualsAndHashCode.Include
    @Builder.Default
    @Setter(AccessLevel.NONE)
    private String id = UUID.randomUUID().toString();

    private String nome;
    private String descrizione;

    @Column(name="data_inizio")
    private LocalDate dataInizio;

    @Column(name="data_fine")
    private LocalDate dataFine;
    private StatoProgetto stato;

}