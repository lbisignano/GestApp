package it.sabanet;

import lombok.*;
import lombok.experimental.SuperBuilder;
import java.util.UUID;

@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Setter
@SuperBuilder
public abstract class Persona {
    @EqualsAndHashCode.Include
    @Setter(AccessLevel.NONE) @Builder.Default private final String id = UUID.randomUUID().toString();
    private String nome;
    private String cognome;
    private String email;
}
