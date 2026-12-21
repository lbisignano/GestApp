package it.sabanet.exception.handler;

import it.sabanet.exception.AssegnazioneNonValidaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import it.sabanet.exception.DipendenteNotFoundException;
import it.sabanet.exception.ProgettoNotFoundException;

import java.time.Instant;
import java.util.*;

//fonte teoria https://www.coddykit.com/it/courses/spring_boot/global-exception-handl@Reing-with-controlleradvice-9296892
@RestControllerAdvice
public class GlobalExceptionHandler {
    //annotation che gestisce un particolare tipo di eccezione
    @ExceptionHandler(DipendenteNotFoundException.class)
    public ResponseEntity<ApiError> dipendenteNonTrovato(DipendenteNotFoundException ex) {

        ApiError error = new ApiError(
                //timestamp
                Instant.now(),
                //status
                HttpStatus.NOT_FOUND.value(),
                //errore associato allo status
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                //messaggio custom dell'eccezione
                ex.getMessage());

        //serializza i valori in questione in formato JSON
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }


    @ExceptionHandler(ProgettoNotFoundException.class)
    public ResponseEntity<ApiError> progettoNonTrovato(ProgettoNotFoundException ex) {

        ApiError error = new ApiError(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(AssegnazioneNonValidaException.class)
    public ResponseEntity<ApiError> assegnazioneNonValida(AssegnazioneNonValidaException ex) {

        ApiError error = new ApiError(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                HttpStatus.BAD_REQUEST.getReasonPhrase(),
                ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> eccezioneNonGestita(Exception ex) {

        ApiError error = new ApiError(
                Instant.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(),
                ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Set<String>> argomentiNonValidi(MethodArgumentNotValidException ex) {

        Set<String> campi = new HashSet<>();
        ex.getBindingResult().getAllErrors().forEach((errore) -> {
            String campo = ((FieldError) errore).getField();
            campi.add(campo);
        });

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(campi);
    }

}
