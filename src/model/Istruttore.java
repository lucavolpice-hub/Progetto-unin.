package model;

public class Istruttore {
    private String nome;
    private String cognome;
    private String specializzazione;

    public Istruttore(String nome, String cognome, String specializzazione) {
        this.nome = nome;
        this.cognome = cognome;
        this.specializzazione = specializzazione;
    }

    public void assegnaCorso(Corso corso) {
        // Logica per assegnare un corso all'istruttore
    }

    public String getNome() { return nome; }
    public String getCognome() { return cognome; }
    public String getSpecializzazione() { return specializzazione; }
}