package controller;

import model.Palestra;
import model.Utente;

public class Controller {
    private Palestra palestra;

    // Il Controller viene "collegato" alla Palestra (il Model)
    public Controller(Palestra palestra) {
        this.palestra = palestra;
    }

    // Metodo chiamato dalla GUI quando si preme il bottone
    public void registraUtente(String nome) {
        // Creiamo un utente fittizio usando il nome inserito nella GUI
        Utente nuovoUtente = new Utente("ID-001", nome, "CognomeTest", "0000000000", "test@email.com");

        // Lo salviamo nel Model
        palestra.aggiungiUtente(nuovoUtente);

        System.out.println("Utente " + nome + " registrato! Totale iscritti: " + palestra.getListaIscritti().size());
    }
}