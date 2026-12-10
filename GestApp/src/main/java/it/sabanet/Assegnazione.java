package it.sabanet;

import lombok.*;

import java.util.UUID;

@Getter
@AllArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class Assegnazione {
    @EqualsAndHashCode.Include private final String id = UUID.randomUUID().toString();
    private final Dipendente dipendente;
    private final Progetto progetto;
    @Setter private Integer oreAllocate;
    @Setter private String ruoloNelProgetto;

}
