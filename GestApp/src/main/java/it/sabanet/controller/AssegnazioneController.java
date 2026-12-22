package it.sabanet.controller;

import it.sabanet.dto.request.AssegnazioneRequest;
import it.sabanet.dto.response.AssegnazioneResponse;
import it.sabanet.exception.AssegnazioneNonValidaException;
import it.sabanet.service.impl.GestAppServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.IOException;

@RestController
@RequestMapping(value = "/api/assegnazioni")
public class AssegnazioneController {
    private final GestAppServiceImpl service;

    public AssegnazioneController(GestAppServiceImpl ser){
        service = ser;
    }

    @RequestMapping(value = "", method = RequestMethod.POST)
    public AssegnazioneResponse creaAssegnazione(@Valid @RequestBody AssegnazioneRequest request) throws AssegnazioneNonValidaException {
        return service.assegna(request);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminaAssegnazione(@PathVariable("id")
                                                        @NotBlank(message = "Il reparto è obbligatorio")
                                                        @Size(min = 2, max = 50, message = "Il reparto deve essere compreso tra 2 e 50 caratteri")
                                                        String id) throws AssegnazioneNonValidaException {
        service.eliminaAssegnazione(id);
        return ResponseEntity.noContent().build();
    }

    @RequestMapping(value="/stampa", method = RequestMethod.GET, params = "strategia")
    public ResponseEntity<Void> stampaReport(@NotBlank String strategia) throws IOException {
        service.stampaReport(strategia);
        return null;
    }

}
