package it.sabanet;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class Progetto {
    private final String id = UUID.randomUUID().toString();
    private String nome;
    private String descrizione; //opzionale
    private LocalDate dataInizio;
    private LocalDate dataFine;    //opzionale
    private StatoProgetto stato;

    private Progetto(Builder builder){
        this.nome = builder.nome;
        this.descrizione = builder.descrizione;
        this.dataInizio = builder.dataInizio;
        this.dataFine = builder.dataFine;
        this.stato = builder.stato;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setDataInizio(LocalDate data) {
            this.dataInizio = data;
    }

    public void setDataFine(LocalDate data) {
        this.dataFine = data;
    }

    public void setStato(StatoProgetto stato) {
        this.stato = stato;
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

    public LocalDate getDataInizio() {
        return this.dataInizio;
    }

    public Optional<LocalDate> getDataFine() {
        return Optional.ofNullable(this.dataFine);
    }

    public StatoProgetto getStato() {
        return this.stato;
    }

    public static class Builder{
        private String nome;
        private LocalDate dataInizio;
        private StatoProgetto stato;
        private String descrizione;
        private LocalDate dataFine;

        public Builder nome(String nome){
            this.nome = nome;
            return this;
        }

        public Builder dataInizio(LocalDate data){
            this.dataInizio = data;
            return this;
        }

        public Builder stato(StatoProgetto stato){
            this.stato = stato;
            return this;
        }

        public Builder descrizione(String descrizione){
            this.descrizione = descrizione;
            return this;
        }

        public Builder dataFine(LocalDate data){
            this.dataFine = data;
            return this;
        }

        public Progetto build(){
            return new Progetto(this);
        }
    }
}
