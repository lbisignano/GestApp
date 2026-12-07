package it.sabanet;

import java.util.UUID;

public class Assegnazione {
    private String id;
    private Dipendente dipendente;
    private Progetto progetto;
    private Integer ore_allocate;
    private String ruolo_nel_progetto;

    public Assegnazione(Dipendente dip, Progetto pro, Integer ore, String ruolo){
        this.id = UUID.randomUUID().toString();
        this.dipendente = dip;
        this.progetto = pro;
        this.ore_allocate = ore;
        this.ruolo_nel_progetto = ruolo;
    }

    public String getId() {
        return id;
    }

    public Dipendente getDipendente() {
        return dipendente;
    }

    public Progetto getProgetto() {
        return progetto;
    }

    public void setOre_allocate(Integer ore_allocate) {
        this.ore_allocate = ore_allocate;
    }

    public void setRuolo_nel_progetto(String ruolo_nel_progetto) {
        this.ruolo_nel_progetto = ruolo_nel_progetto;
    }

    public Integer getOre_allocate() {
        return ore_allocate;
    }

    public String getRuolo_nel_progetto() {
        return ruolo_nel_progetto;
    }
}
