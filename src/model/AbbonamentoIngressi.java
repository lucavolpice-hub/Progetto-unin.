package model;
import java.time.LocalDate;

public class AbbonamentoIngressi extends Abbonamento {
    private int ingressiRimanenti;

    public AbbonamentoIngressi(String idAbbonamento, LocalDate dataInizio, LocalDate dataFine, int numeroIngressi) {
        super(idAbbonamento, "A Ingressi", dataInizio, dataFine);
        this.ingressiRimanenti = numeroIngressi;
    }

    @Override
    public void attiva() { System.out.println("Abbonamento a ingressi attivato."); }

    @Override
    public void rinnova() { System.out.println("Abbonamento a ingressi rinnovato."); }
}