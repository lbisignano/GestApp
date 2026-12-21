package it.sabanet.exception;

/*
L'eccezione è unchecked perché si verifica quando il progetto indicato non è presente nella lista progetti.
Questa è una situazione che non permette di avere strade alternative, infatti non possiamo
prendere un progetto a caso.
 */
public class ProgettoNotFoundException extends RuntimeException {
    public ProgettoNotFoundException(String message) {
        super(message);
    }
}
