package it.sabanet.service;

import it.sabanet.dto.request.AssegnazioneRequest;
import it.sabanet.dto.request.DipendenteRequest;
import it.sabanet.dto.request.ProgettoRequest;
import it.sabanet.dto.response.AssegnazioneResponse;
import it.sabanet.dto.response.DipendenteResponse;
import it.sabanet.dto.response.ProgettoResponse;
import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import it.sabanet.exception.*;
import java.util.List;

public interface GestAppService {

    void stampaReport();

    //metodi service dipendente
    DipendenteResponse aggiungiDipendente(DipendenteRequest request);
    List<DipendenteResponse> getDipendenti();
    List<DipendenteResponse> getDipendentiPerReparto(String reparto);
    DipendenteResponse getDipendenteById(String id);
    List<DipendenteResponse> getDipendentiSenzaProgetti();

    //metodi service progetto
    ProgettoResponse aggiungiProgetto(ProgettoRequest request);
    List<ProgettoResponse> getProgetti();
    List<ProgettoResponse> getProgettiInCorso();
    ProgettoResponse getProgettobyId(String id);

    //metodi service assegnazione
    AssegnazioneResponse assegna(AssegnazioneRequest request) throws AssegnazioneNonValidaException;
    Integer getTotaleOrePer(String dipendenteId);
    ProgettoResponse getProgettoConPiuOre();
}
