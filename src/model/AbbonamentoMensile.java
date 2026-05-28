package model;
import java.time.LocalDate;

public class AbbonamentoMensile extends Abbonamento {

    public AbbonamentoMensile(String idAbbonamento, LocalDate dataInizio, LocalDate dataFine) {
        super(idAbbonamento, "Mensile", dataInizio, dataFine);
    }

    @Override
    public void attiva() {
        System.out.println("Abbonamento mensile attivato.");
    }

    @Override
    public void rinnova() {
        System.out.println("Abbonamento mensile rinnovato.");
    }
}