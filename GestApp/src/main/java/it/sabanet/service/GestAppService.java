package it.sabanet.service;

import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import it.sabanet.exception.*;
import it.sabanet.exception.*;
import java.util.List;

public interface GestAppService {
    void aggiungiDipendente(Dipendente d);
    void aggiungiProgetto(Progetto p);
    void assegna(Dipendente d, Progetto p, Integer ore, String ruolo) throws AssegnazioneNonValidaException;
    List<Dipendente> getDipendenti();
    List<Progetto> getProgetti();
    List<Dipendente> getDipendentiPerReparto(String reparto);
    List<Progetto> getProgettiInCorso();
    List<Dipendente> getDipendentiSenzaProgetti();
    Integer getTotaleOrePer(Dipendente d);
    Progetto getProgettoConPiuOre();
    void stampaReport();
    Dipendente getDipendenteById(String id);
    Progetto getProgettobyId(String id);

}
