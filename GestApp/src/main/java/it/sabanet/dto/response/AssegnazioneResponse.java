package it.sabanet.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
public class AssegnazioneResponse {
    private String id;

    private String dipendenteId;

    private String progettoId;

    private Integer oreAllocate;

    private String ruoloNelProgetto;
}
