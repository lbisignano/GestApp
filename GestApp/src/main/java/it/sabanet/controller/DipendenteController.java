package it.sabanet.controller;

import it.sabanet.dto.request.DipendenteRequest;
import it.sabanet.dto.response.DipendenteResponse;
import it.sabanet.dto.response.ProgettoResponse;
import it.sabanet.dto.request.adapter.DipendenteAdapter;
import it.sabanet.service.impl.GestAppServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/dipendenti")
@Validated
public class DipendenteController {
    private final GestAppServiceImpl service;
    private final DipendenteAdapter dipendenteAdapter;

    public DipendenteController(GestAppServiceImpl ser, DipendenteAdapter adp){
        this.service = ser;
        this.dipendenteAdapter = adp;
    }

    @RequestMapping(value = "", method = RequestMethod.GET)
    public List<DipendenteResponse> getDipendenti(){
        return service.getDipendenti();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public DipendenteResponse getDipendentiPerId(@PathVariable
                                                     @Size(min=36, max=36, message = "L'id deve essere di 36 caratteri")
                                                     @NotBlank(message = "L'id è obbligatorio")
                                                     String id){
        return service.getDipendenteById(id);
    }

    @RequestMapping(params = "reparto")
    public List<DipendenteResponse> getDipendentiPerReparto(@NotBlank(message = "Il reparto è obbligatorio")
                                                                @Size(min = 2, max = 50, message = "Il reparto deve essere compreso tra 2 e 50 caratteri")
                                                                String reparto){
        return service.getDipendentiPerReparto(reparto);
    }

    @RequestMapping(value = "", method = RequestMethod.POST)
    public ResponseEntity<DipendenteResponse> aggiungiDipendente(@Valid @RequestBody DipendenteRequest request){
        DipendenteResponse nuovoDipendente = service.aggiungiDipendente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuovoDipendente);
    }


    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<DipendenteResponse> aggiornaDipendente(@PathVariable("id")
                                                                     @Size(min=36, max=36, message = "L'id deve essere di 36 caratteri")
                                                                     @NotBlank(message = "L'id è obbligatorio")
                                                                     String id,
                                                                 @Valid @RequestBody DipendenteRequest request){
        DipendenteResponse dipendenteAggiornato = service.aggiornaDipendente(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(dipendenteAggiornato);
    }

    @RequestMapping(value="/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminaDipendente(@PathVariable("id")
                                                      @Size(min=36, max=36, message = "L'id deve essere di 36 caratteri")
                                                      @NotBlank(message = "L'id è obbligatorio")
                                                      String id){
        service.cancellaDipendente(id);
        return ResponseEntity.noContent().build();
    }

    @RequestMapping(value = "/{id}/progetti", method = RequestMethod.GET)
    public List<ProgettoResponse> getProgettiDiDipendente(@PathVariable("id")
                                                              @Size(min=36, max=36, message = "L'id deve essere di 36 caratteri")
                                                              @NotBlank(message = "L'id è obbligatorio")
                                                              String id){
        return service.getProgettiDiDipendente(id);
    }

    @RequestMapping(value="/csv", method = RequestMethod.POST)
    public ResponseEntity<DipendenteResponse> creaDipendenteCSV(@RequestBody String csv) throws IOException {
        DipendenteResponse response = service.aggiungiDipendente(dipendenteAdapter.toDipendenteRequest(csv));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


}
