package it.sabanet.dto.response;

import it.sabanet.model.StatoProgetto;
import lombok.*;

import java.time.LocalDate;

@Getter
@AllArgsConstructor
@Builder
public class ProgettoResponse {
    private String id;
    private String nome;
    private String descrizione;
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private StatoProgetto stato;
}
