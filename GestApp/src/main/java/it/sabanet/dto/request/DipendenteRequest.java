package it.sabanet.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DipendenteRequest {
    private String nome;

    private String cognome;

    private String email;

    private String ruolo;

    private String reparto;

}
