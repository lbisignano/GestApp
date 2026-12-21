package it.sabanet.controller;

import it.sabanet.dto.request.DipendenteRequest;
import it.sabanet.dto.request.ProgettoRequest;
import it.sabanet.dto.response.DipendenteResponse;
import it.sabanet.dto.response.ProgettoResponse;
import it.sabanet.model.StatoProgetto;
import it.sabanet.service.impl.GestAppServiceImpl;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/progetti")
public class ProgettoController {
    private final GestAppServiceImpl service;

    public ProgettoController(GestAppServiceImpl ser){
        service = ser;
    }

    @RequestMapping(value = "", method = RequestMethod.GET)
    public List<ProgettoResponse> getProgetti(){
        return service.getProgetti();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public ProgettoResponse getProgettoPerId(@PathVariable("id")
                                                 @NotBlank(message = "Il reparto è obbligatorio")
                                                 @Size(min = 2, max = 50, message = "Il reparto deve essere compreso tra 2 e 50 caratteri")
                                                 String id){
        return service.getProgettobyId(id);
    }


    @RequestMapping(value = "/cerca", method = RequestMethod.GET)
    public ResponseEntity<List<ProgettoResponse>> getProgettoPerFiltri(@RequestParam(required = false, name = "stato")StatoProgetto stato,
                                                                       @RequestParam(required = false, name = "dtInizio") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dtInizio,
                                                                       @RequestParam(required = false, name = "dtFine") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dtFine,
                                                                       @RequestParam(required = false, name = "minDipendenti") Integer minDipendenti){
        List<ProgettoResponse> progettiFiltrati = service.getProgettiConFiltro(stato, dtInizio, dtFine, minDipendenti);
        return ResponseEntity.ok(progettiFiltrati);
    }

    @RequestMapping(value = "", method = RequestMethod.POST)
    public ResponseEntity<ProgettoResponse> aggiungiProgetto(@Valid @RequestBody ProgettoRequest request){
        ProgettoResponse nuovoProgetto = service.aggiungiProgetto(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuovoProgetto);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<ProgettoResponse> aggiornaProgetto(@PathVariable("id")
                                                                 @NotBlank(message = "Il reparto è obbligatorio")
                                                                 @Size(min = 2, max = 50, message = "Il reparto deve essere compreso tra 2 e 50 caratteri")
                                                                 String id,
                                                             @Valid @RequestBody ProgettoRequest request){
        ProgettoResponse progettoAggiornato = service.aggiornaProgetto(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(progettoAggiornato);
    }

    @RequestMapping(value = "/{id}/stato", method = RequestMethod.PATCH)
    public ResponseEntity<ProgettoResponse> aggiornaStato(@PathVariable("id")
                                                              @NotBlank(message = "Il reparto è obbligatorio")
                                                              @Size(min = 2, max = 50, message = "Il reparto deve essere compreso tra 2 e 50 caratteri")
                                                              String id,
                                                          @Valid @RequestBody ProgettoRequest request){
        ProgettoResponse progettoAggiornato = service.aggiornaStatoProgetto(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(progettoAggiornato);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminaProgetto(@PathVariable("id")
                                                    @NotBlank(message = "Il reparto è obbligatorio")
                                                    @Size(min = 2, max = 50, message = "Il reparto deve essere compreso tra 2 e 50 caratteri")
                                                    String id){
        service.eliminaProgetto(id);
        return ResponseEntity.noContent().build();
    }

    @RequestMapping(value = "/{id}/dipendenti", method = RequestMethod.GET)
    public List<DipendenteResponse> getDipendentiDiProgetto(@PathVariable("id")
                                                                @NotBlank(message = "Il reparto è obbligatorio")
                                                                @Size(min = 2, max = 50, message = "Il reparto deve essere compreso tra 2 e 50 caratteri")
                                                                String id){
        return service.getDipendentiDiProgetto(id);
    }


}
