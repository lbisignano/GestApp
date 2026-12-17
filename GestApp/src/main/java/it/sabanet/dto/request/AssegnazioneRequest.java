package it.sabanet.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssegnazioneRequest {
    private String dipendenteId;

    private String progettoId;

    private Integer oreAllocate;

    private String ruoloNelProgetto;
}
