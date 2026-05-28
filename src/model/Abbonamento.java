package model;
import java.time.LocalDate;

public abstract class Abbonamento {
    protected String idAbbonamento;
    protected String tipo;
    protected LocalDate dataInizio;
    protected LocalDate dataFine;

    public Abbonamento(String idAbbonamento, String tipo, LocalDate dataInizio, LocalDate dataFine) {
        this.idAbbonamento = idAbbonamento;
        this.tipo = tipo;
        this.dataInizio = dataInizio;
        this.dataFine = dataFine;
    }

    public abstract void attiva();
    public abstract void rinnova();

    public String getIdAbbonamento() { return idAbbonamento; }
    public String getTipo() { return tipo; }
    public LocalDate getDataInizio() { return dataInizio; }
    public LocalDate getDataFine() { return dataFine; }
}