package it.sabanet;

import java.time.LocalDate;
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
        this.nome = nome;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setData_inizio(LocalDate data_inizio) {
        this.data_inizio = data_inizio;
    }

    public void setData_fine(LocalDate data_fine) {
        this.data_fine = data_fine;
    }

    public void setStato(StatoProgetto stato) {
        this.stato = stato;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public LocalDate getData_inizio() {
        return data_inizio;
    }

    public LocalDate getData_fine() {
        return data_fine;
    }

    public StatoProgetto getStato() {
        return stato;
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
