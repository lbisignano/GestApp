package it.sabanet.exception;

/*
L'eccezione è unchecked perché si verifica quando il dipendente indicato non è presente nella lista dipendenti.
Questa è una situazione che non permette di avere strade alternative, infatti non possiamo
prendere un dipendente a caso.
 */
public class DipendenteNotFoundException extends RuntimeException {
    public DipendenteNotFoundException(String message) {
        super(message);
    }
}
