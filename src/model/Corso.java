package model;
import java.util.ArrayList;
import java.util.List;

public class Corso {
    private String idCorso;
    private String nome;
    private String orario;
    private Istruttore istruttore;
    private Sala sala;
    private List<PrenotazioneCorso> prenotazioni;

    public Corso(String idCorso, String nome, String orario, Istruttore istruttore, Sala sala) {
        this.idCorso = idCorso;
        this.nome = nome;
        this.orario = orario;
        this.istruttore = istruttore;
        this.sala = sala;
        this.prenotazioni = new ArrayList<>();
    }

    public void aggiungiPrenotazione(PrenotazioneCorso prenotazione) {
        prenotazioni.add(prenotazione);
    }

    public boolean verificaPostiDisponibili() {
        return prenotazioni.size() < sala.getCapienza();
    }

    public String getIdCorso() { return idCorso; }
    public String getNome() { return nome; }
    public String getOrario() { return orario; }
    public Istruttore getIstruttore() { return istruttore; }
    public Sala getSala() { return sala; }
}