package model;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Palestra {
    private String nome;
    private String indirizzo;
    private String orariApertura;
    private List<Utente> listaIscritti;
    private List<Corso> listaCorsi;

    public Palestra(String nome, String indirizzo, String orariApertura) {
        this.nome = nome;
        this.indirizzo = indirizzo;
        this.orariApertura = orariApertura;
        this.listaIscritti = new ArrayList<>();
        this.listaCorsi = new ArrayList<>();
    }

    public void aggiungiUtente(Utente utente) {
        listaIscritti.add(utente);
    }

    public void aggiungiCorso(Corso corso) {
        listaCorsi.add(corso);
    }

    public String getNome() { return nome; }
    public String getIndirizzo() { return indirizzo; }
    public String getOrariApertura() { return orariApertura; }
    public List<Utente> getListaIscritti() { return listaIscritti; }
    public List<Corso> getListaCorsi() { return listaCorsi; }

    public static class AbbonamentoMensile extends Abbonamento {
        public AbbonamentoMensile(String idAbbonamento, LocalDate dataInizio, LocalDate dataFine) {
            super(idAbbonamento, "Mensile", dataInizio, dataFine);
        }

        @Override
        public void attiva() { System.out.println("Abbonamento mensile attivato."); }

        @Override
        public void rinnova() { System.out.println("Abbonamento mensile rinnovato."); }
    }
}