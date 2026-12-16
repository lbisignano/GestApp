package it.sabanet.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@Builder
public class DipendenteResponse {
    private String id;
    private String nome;
    private String cognome;
    private String email;
    private String reparto;
    private String ruolo;

}
