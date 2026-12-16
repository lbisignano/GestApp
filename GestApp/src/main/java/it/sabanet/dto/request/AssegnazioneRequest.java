package it.sabanet.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class AssegnazioneRequest {
    private String dipendenteId;

    private String progettoId;

    private Integer oreAllocate;

    private String ruoloNelProgetto;
}
