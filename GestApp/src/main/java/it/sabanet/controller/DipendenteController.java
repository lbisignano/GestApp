package it.sabanet.controller;

import it.sabanet.dto.request.DipendenteRequest;
import it.sabanet.dto.response.DipendenteResponse;
import it.sabanet.dto.response.ProgettoResponse;
import it.sabanet.service.impl.GestAppServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dipendenti")
public class DipendenteController {
    private final GestAppServiceImpl service;

    public DipendenteController(GestAppServiceImpl ser){
        service = ser;
    }

    @RequestMapping(value = "", method = RequestMethod.GET)
    public List<DipendenteResponse> getDipendenti(){
        return service.getDipendenti();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET)
    public DipendenteResponse getDipendentiPerId(@PathVariable("id")String id){
        return service.getDipendenteById(id);
    }

    @RequestMapping(params = "reparto")
    public List<DipendenteResponse> getDipendentiPerReparto(@RequestParam String reparto){
        return service.getDipendentiPerReparto(reparto);
    }

    @RequestMapping(value = "", method = RequestMethod.POST)
    public ResponseEntity<DipendenteResponse> aggiungiDipendente(@RequestBody DipendenteRequest request){
        DipendenteResponse nuovoDipendente = service.aggiungiDipendente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuovoDipendente);
    }


    @RequestMapping(value = "/{id}", method = RequestMethod.PUT)
    public ResponseEntity<DipendenteResponse> aggiornaDipendente(@PathVariable("id") String id, @RequestBody DipendenteRequest request){
        DipendenteResponse dipendenteAggiornato = service.aggiornaDipendente(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(dipendenteAggiornato);
    }

    @RequestMapping(value="/{id}", method = RequestMethod.DELETE)
    public ResponseEntity<Void> eliminaDipendente(@PathVariable("id") String id){
        service.cancellaDipendente(id);
        return ResponseEntity.noContent().build();
    }

    @RequestMapping(value = "/{id}/progetti", method = RequestMethod.GET)
    public List<ProgettoResponse> getProgettiDiDipendente(@PathVariable("id") String id){
        return service.getProgettiDiDipendente(id);
    }


}
