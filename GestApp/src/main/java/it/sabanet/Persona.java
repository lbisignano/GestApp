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

    public void setNome(String nome) {
        if(nome!=null){
            this.nome = nome;
        } else{
            System.out.println("Non hai inserito il nome.");
        }

    }

    public void setCognome(String cognome) {
        if(cognome!=null){
            this.cognome = cognome;
        } else{
            System.out.println("Non hai inserito il cognome");
        }
    }

    public void setEmail(String email) {
        if(email!=null){
            this.email = email;
        } else{
            System.out.println("Non hai inserito l'email");
        }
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
