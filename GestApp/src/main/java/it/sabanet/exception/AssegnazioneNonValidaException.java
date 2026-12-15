package it.sabanet.exception;

/*
L'eccezione è checked perché si verifica quando il dipendente selezionato dall'utente è stato già assegnato
al progetto indicato oppure quando si cerca di assegnare un progetto ANNULLATO o COMPLETATO
 */
public class AssegnazioneNonValidaException extends Exception {
    public AssegnazioneNonValidaException(String message) {
        super(message);
    }

    public AssegnazioneNonValidaException(String message, String id) {
        super(message + id);
    }
}
