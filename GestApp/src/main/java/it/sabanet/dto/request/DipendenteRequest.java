package it.sabanet.dto.request;

import lombok.*;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DipendenteRequest {
    @Size(min = 2, max = 50, message = "Il nome deve essere compreso tra 2 e 50 caratteri")
    private String nome;

    @Size(min = 2, max = 50, message = "Il cognome deve essere compreso tra 2 e 50 caratteri")
    private String cognome;

    @Email
    private String email;

    @Size(min = 2, max = 50, message = "Il ruolo deve essere compreso tra 2 e 50 caratteri")
    private String ruolo;

    @Size(min = 2, max = 50, message = "Il reparto deve essere compreso tra 2 e 50 caratteri")
    private String reparto;

}
