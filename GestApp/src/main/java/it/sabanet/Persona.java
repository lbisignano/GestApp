package it.sabanet;

import lombok.*;

import java.util.UUID;

@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Setter
@AllArgsConstructor(access = AccessLevel.PROTECTED)
public abstract class Persona {
    @EqualsAndHashCode.Include
    @Setter(AccessLevel.NONE) protected final String id = UUID.randomUUID().toString();
    protected String nome;
    protected String cognome;
    protected String email;
}
