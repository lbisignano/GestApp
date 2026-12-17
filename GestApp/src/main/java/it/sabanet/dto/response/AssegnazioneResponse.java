package it.sabanet.dto.response;

import lombok.*;

@Getter
@AllArgsConstructor
@Builder
public class AssegnazioneResponse {
    private String id;

    private String dipendenteId;

    private String progettoId;

    private Integer oreAllocate;

    private String ruoloNelProgetto;
}
