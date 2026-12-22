package it.sabanet.service;

import it.sabanet.dto.request.AssegnazioneRequest;
import it.sabanet.dto.request.DipendenteRequest;
import it.sabanet.dto.request.ProgettoRequest;
import it.sabanet.dto.response.AssegnazioneResponse;
import it.sabanet.dto.response.DipendenteResponse;
import it.sabanet.dto.response.ProgettoResponse;
import it.sabanet.model.StatoProgetto;
import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import it.sabanet.exception.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public interface GestAppService {

    void stampaReport(String tipo) throws IOException;

    //metodi service dipendente
    DipendenteResponse aggiungiDipendente(DipendenteRequest request);
    DipendenteResponse aggiornaDipendente(String id, DipendenteRequest request);
    void cancellaDipendente(String id);
    List<DipendenteResponse> getDipendenti();
    List<DipendenteResponse> getDipendentiPerReparto(String reparto);
    DipendenteResponse getDipendenteById(String id);
    List<DipendenteResponse> getDipendentiSenzaProgetti();
    List<ProgettoResponse> getProgettiDiDipendente(String id);

    //metodi service progetto
    ProgettoResponse aggiungiProgetto(ProgettoRequest request);
    ProgettoResponse aggiornaProgetto(String id, ProgettoRequest request);
    ProgettoResponse aggiornaStatoProgetto(String id, ProgettoRequest request);
    void eliminaProgetto(String id);
    List<ProgettoResponse> getProgetti();
    List<ProgettoResponse> getProgettiInCorso();
    ProgettoResponse getProgettobyId(String id);
    List<ProgettoResponse> getProgettiConFiltro(StatoProgetto stato, LocalDate dtInizio, LocalDate dtFine, Integer minDipendenti);
    List<DipendenteResponse> getDipendentiDiProgetto(String id);

    //metodi service assegnazione
    AssegnazioneResponse assegna(AssegnazioneRequest request) throws AssegnazioneNonValidaException;
    void eliminaAssegnazione(String id) throws AssegnazioneNonValidaException;
    Integer getTotaleOrePer(String dipendenteId);
    ProgettoResponse getProgettoConPiuOre();
}
