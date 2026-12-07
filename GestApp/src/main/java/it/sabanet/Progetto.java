package it.sabanet;

import com.sun.istack.internal.NotNull;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@ToString
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder(builderMethodName = "builderObbligatorio")

public class Progetto {
    @EqualsAndHashCode.Include @lombok.Builder.Default @Setter(AccessLevel.NONE) private final String id = UUID.randomUUID().toString();
    private String nome;
    private String descrizione; //opzionale
    private LocalDate data_inizio;
    private LocalDate data_fine;    //opzionale
    private StatoProgetto stato;

    public static ProgettoBuilder builder(@NotNull String nome, @NotNull LocalDate dt_inizio, @NotNull StatoProgetto st){
        return builderObbligatorio().nome(nome).data_inizio(dt_inizio).stato(st);
    }
}
