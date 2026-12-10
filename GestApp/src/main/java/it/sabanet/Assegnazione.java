package it.sabanet;

import java.util.UUID;

public class Assegnazione {
    private String id;
    private Dipendente dipendente;
    private Progetto progetto;
    private Integer oreAllocate;
    private String ruoloNelProgetto;

    public Assegnazione(Dipendente dip, Progetto pro, Integer ore, String ruolo){
        this.id = UUID.randomUUID().toString();
        this.dipendente = dip;
        this.progetto = pro;
        this.oreAllocate = ore;
        this.ruoloNelProgetto = ruolo;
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

    public void setOreAllocate(Integer ore) {
        this.oreAllocate = ore;
    }

    public void setRuoloNelProgetto(String ruolo) {
        this.ruoloNelProgetto = ruolo;
    }

    public Integer getOreAllocate() {
        return oreAllocate;
    }

    public String getRuoloNelProgetto() {
        return ruoloNelProgetto;
    }
}
