package model;
import java.util.ArrayList;
import java.util.List;

public class Utente {
    private String idCliente;
    private String nome;
    private String cognome;
    private String numeroCell;
    private String email;
    private List<Abbonamento> abbonamenti;

    public Utente(String idCliente, String nome, String cognome, String numeroCell, String email) {
        this.idCliente = idCliente;
        this.nome = nome;
        this.cognome = cognome;
        this.numeroCell = numeroCell;
        this.email = email;
        this.abbonamenti = new ArrayList<>();
    }

    public void aggiungiAbbonamento(Abbonamento abbonamento) {
        this.abbonamenti.add(abbonamento);
    }

    public String getIdCliente() { return idCliente; }
    public String getNome() { return nome; }
    public String getCognome() { return cognome; }
    public String getNumeroCell() { return numeroCell; }
    public String getEmail() { return email; }
    public List<Abbonamento> getAbbonamenti() { return abbonamenti; }
}