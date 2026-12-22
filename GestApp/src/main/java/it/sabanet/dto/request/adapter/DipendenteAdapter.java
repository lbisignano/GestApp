package it.sabanet.dto.request.adapter;

import it.sabanet.dto.request.DipendenteRequest;
import org.springframework.stereotype.Component;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import javax.validation.Validator;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.Set;

@Component(value = "cvs")
public class DipendenteAdapter {
    private final Validator validator;

    public DipendenteAdapter(Validator valid){
        validator = valid;
    }
    /*
    record csv ipotetico che viene da un altro software che organizza i dati in questo  formato:

    primo_nome; secondo_nome; cognome; email; reparto; ruolo;
    Leonardo; Antonio; Bisignano; L.BISIGNANO@SABANET.IT; Sviluppo; -

    diventa

    nome: Leonardo Antonio
    cognome: Bisignano
    email: l.bisignano@sabanet.it
    reparto: sviluppo
    ruolo: null

    1 i due nomi vanno insieme
    2 vanno tolti gli spazi di inizio e fine
    3 email, reparto e ruolo in minuscolo
    4 se sono vuoti, o c'è '-' o solo spazi allora null

     */
    public DipendenteRequest toDipendenteRequest(String csv) throws IOException {
        BufferedReader reader = new BufferedReader(new StringReader(csv));
        String header = reader.readLine();
        String record = reader.readLine();

        String[] campi = record.split(";");
        StringBuilder stringBuilder = new StringBuilder();

        if(!(campi[0].isEmpty() || campi[0].trim().equals("N/A") || campi[0].trim().equals("null") || campi[0].trim().equals("-"))){
            stringBuilder.append(campi[0].trim());
        }
        if(!(campi[1].isEmpty() || campi[1].trim().equals("N/A") || campi[1].trim().equals("null") || campi[1].trim().equals("-"))){
            if(stringBuilder.length() != 0){
                stringBuilder.append(" ");
            }
            stringBuilder.append(campi[1].trim());
        }

        String nome = stringBuilder.toString().trim();
        if(nome.trim().isEmpty()){
            nome = null;
        }


        String cognome;
        if(campi[2].trim().isEmpty() || campi[2].trim().equals("N/A") || campi[2].trim().equals("null") || campi[2].trim().equals("-")){
            cognome = null;

        } else{
            cognome = campi[2].trim();
        }

        String email;
        if(campi[3].trim().isEmpty() || campi[3].trim().equals("N/A") || campi[3].trim().equals("null") || campi[3].trim().equals("-")){
            email = null;

        } else{
            email = campi[3].trim().toLowerCase();
        }


        String reparto;
        if(campi[4].trim().isEmpty() || campi[4].trim().equals("N/A") || campi[4].trim().equals("null") || campi[4].trim().equals("-")){
            reparto = null;

        } else{
        reparto = campi[4].trim().toLowerCase();
        }

        String ruolo;
        if(campi[5].trim().isEmpty() || campi[5].trim().equals("N/A") || campi[5].trim().equals("null") || campi[5].trim().equals("-")){
            ruolo = null;

        } else{
            ruolo = campi[5].trim().toLowerCase();
        }

        DipendenteRequest request = DipendenteRequest.builder()
                .nome(nome)
                .cognome(cognome)
                .email(email)
                .reparto(reparto)
                .ruolo(ruolo).build();

        Set<ConstraintViolation<DipendenteRequest>> violazioni = validator.validate(request);
        if(!violazioni.isEmpty()){
            throw new ConstraintViolationException(violazioni);
        }

        return request;
    }
}
