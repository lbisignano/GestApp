package it.sabanet.dto.request;

import it.sabanet.model.StatoProgetto;
import lombok.*;

import javax.validation.constraints.Max;
import javax.validation.constraints.Size;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgettoRequest {
    @Size(min=2, max=100, message = "Il nome del progetto deve essere compreso tra 2 e 100 caratteri")
    private String nome;

    @Size(max = 500, message = "La descrizione del progetto può avere un massimo di 500 caratteri")
    private String descrizione;

    private LocalDate dataInizio;

    private LocalDate dataFine;

    private StatoProgetto stato;

}
