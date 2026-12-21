package it.sabanet.dto.request;

import lombok.*;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PositiveOrZero;
import javax.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssegnazioneRequest {
    @NotNull
    @NotBlank
    private String dipendenteId;

    @NotNull
    @NotBlank
    private String progettoId;

    @PositiveOrZero(message = "Il numero di ore allocate non può essere negativo")
    private Integer oreAllocate;

    @Size(min=3, max=50, message = "Il ruolo nel progetto deve essere compreso tra 3 e 50 caratteri")
    private String ruoloNelProgetto;
}
