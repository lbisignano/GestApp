package it.sabanet;

/*
L'eccezione è checked perché si verifica quando il dipendente selezionato dall'utente è stato già assegnato
al progetto indicato. Possiamo gestirla nel senso che possiamo recuperare l'assegnazione già presente e dare l'id
oltre che un messaggio.
 */
public class AssegnazioneNonValidaException extends Exception {
    public AssegnazioneNonValidaException(String message) {
        super(message);
    }

    public AssegnazioneNonValidaException(String message, String id) {
        super(message + id);
    }
}
