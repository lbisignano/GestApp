package it.sabanet.controller;

import it.sabanet.dto.request.AssegnazioneRequest;
import it.sabanet.dto.response.AssegnazioneResponse;
import it.sabanet.exception.AssegnazioneNonValidaException;
import it.sabanet.service.impl.GestAppServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/assegnazioni")
public class AssegnazioneController {
    private final GestAppServiceImpl service;

    public AssegnazioneController(GestAppServiceImpl ser){
        service = ser;
    }

    @RequestMapping(value = "", method = RequestMethod.POST)
    public AssegnazioneResponse creaAssegnazione(@RequestBody AssegnazioneRequest request) throws AssegnazioneNonValidaException {
        return service.assegna(request);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminaAssegnazione(@PathVariable("id") String id) throws AssegnazioneNonValidaException {
        service.eliminaAssegnazione(id);
        return ResponseEntity.noContent().build();
    }

}
