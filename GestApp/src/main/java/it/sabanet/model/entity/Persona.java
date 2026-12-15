package it.sabanet.model.entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Getter
@Setter
@SuperBuilder
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Persona {
    @Id
    @EqualsAndHashCode.Include
    @Setter(AccessLevel.NONE)
    @Builder.Default
    private String id = UUID.randomUUID().toString();

    private String nome;
    private String cognome;
    private String email;
}