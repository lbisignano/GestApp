package it.sabanet;

import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@ToString
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder

public class Progetto {
    @EqualsAndHashCode.Include @Builder.Default @Setter(AccessLevel.NONE) private final String id = UUID.randomUUID().toString();
    private String nome;
    private String descrizione;
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private StatoProgetto stato;

}