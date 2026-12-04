package it.sabanet;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class Progetto {
    private final String id;
    private String nome;
    private String descrizione; //opzionale
    private LocalDate data_inizio;
    private LocalDate data_fine;    //opzionale
    private StatoProgetto stato;

    private Progetto(Builder builder){
        this.id = builder.id;
        this.nome = builder.nome;
        this.data_inizio = builder.data_inizio;
        this.stato = builder.stato;
    }

    public void setNome(String nome) {
        if(nome != null){
            this.nome = nome;
        } else{
            System.out.println("Il nome del progetto non può essere nullo.");
        }
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setData_inizio(LocalDate data_inizio) {
        if(data_inizio != null){
            this.data_inizio = data_inizio;
        } else{
            System.out.println("La data di inizio non può essere nulla");
        }
    }

    public void setData_fine(LocalDate data_fine) {
        this.data_fine = data_fine;
    }

    public void setStato(StatoProgetto stato) {
        if(stato != null){
            this.stato = stato;
        } else{
            System.out.println("Lo stato non può essere nullo.");
        }
    }

    public String getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public Optional<String> getDescrizione() {
        return Optional.ofNullable(this.descrizione);
    }

    public LocalDate getData_inizio() {
        return this.data_inizio;
    }

    public Optional<LocalDate> getData_fine() {
        return Optional.ofNullable(this.data_fine);
    }

    public StatoProgetto getStato() {
        return this.stato;
    }

    public static class Builder{
        private final String id;
        private String nome;
        private LocalDate data_inizio;
        private StatoProgetto stato;

        private String descrizione;
        private LocalDate data_fine;


        public Builder(String nome, LocalDate data_inizio, StatoProgetto stato){
            this.id = UUID.randomUUID().toString();;
            this.nome = nome;
            this.data_inizio = data_inizio;
            this.stato = stato;
        }

        public Builder descrizione(String descrizione){
            this.descrizione = descrizione;
            return this;
        }

        public Builder data_fine(LocalDate data_fine){
            this.data_fine = data_fine;
            return this;
        }

        public Progetto build(){
            return new Progetto(this);
        }

    }

}
