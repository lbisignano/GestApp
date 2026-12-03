package it.sabanet;

public abstract class Persona {
    protected String id;
    protected String nome;
    protected String cognome;
    protected String email;

    public Persona(String id, String nome, String cognome, String email){
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getCognome() {
        return cognome;
    }
}
