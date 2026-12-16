package it.sabanet.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DipendenteRequest {
    private String nome;

    private String cognome;

    private String email;

    private String ruolo;

    private String reparto;

}
