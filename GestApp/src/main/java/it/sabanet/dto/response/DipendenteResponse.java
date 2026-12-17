package it.sabanet.dto.response;

import lombok.*;


@Getter
@AllArgsConstructor
@Builder
public class DipendenteResponse {
    private String id;
    private String nome;
    private String cognome;
    private String email;
    private String reparto;
    private String ruolo;

}
