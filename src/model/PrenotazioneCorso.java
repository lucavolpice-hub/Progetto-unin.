package model;
import java.time.LocalDate;

public class PrenotazioneCorso {
    private String idPrenotazione;
    private LocalDate dataPrenotazione;
    private String stato;
    private Utente utente;
    private Corso corso;

    public PrenotazioneCorso(String idPrenotazione, LocalDate dataPrenotazione, Utente utente, Corso corso) {
        this.idPrenotazione = idPrenotazione;
        this.dataPrenotazione = dataPrenotazione;
        this.stato = "In attesa";
        this.utente = utente;
        this.corso = corso;
    }

    public void conferma() { this.stato = "Confermata"; }
    public void annulla() { this.stato = "Annullata"; }

    public String getIdPrenotazione() { return idPrenotazione; }
    public LocalDate getDataPrenotazione() { return dataPrenotazione; }
    public String getStato() { return stato; }
    public Utente getUtente() { return utente; }
    public Corso getCorso() { return corso; }
}