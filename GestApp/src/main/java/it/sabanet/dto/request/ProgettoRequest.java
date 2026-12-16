package it.sabanet.dto.request;

import it.sabanet.model.StatoProgetto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class ProgettoRequest {
    private String nome;

    private String descrizione;

    private LocalDate dataInizio;

    private LocalDate dataFine;

    private StatoProgetto stato;

}
