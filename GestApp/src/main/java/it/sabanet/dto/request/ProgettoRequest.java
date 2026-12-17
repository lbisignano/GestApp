package it.sabanet.dto.request;

import it.sabanet.model.StatoProgetto;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgettoRequest {
    private String nome;

    private String descrizione;

    private LocalDate dataInizio;

    private LocalDate dataFine;

    private StatoProgetto stato;

}
