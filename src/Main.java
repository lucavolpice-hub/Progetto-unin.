//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import controller.Controller;
import gui.FitnessGUI;
import model.Palestra;

public class Main {
    public static void main(String[] args) {
        // 1. Creiamo il Model (i dati della palestra in memoria)
        Palestra miaPalestra = new Palestra("Glow Fitness Club", "Via dell'Università 10", "07:00 - 23:00");

        // 2. Creiamo il Controller e gli passiamo il Model appena creato
        Controller controller = new Controller(miaPalestra);

        // 3. Creiamo la GUI, le colleghiamo il Controller e la accendiamo!
        FitnessGUI interfaccia = new FitnessGUI(controller);
        interfaccia.setVisible(true);
    }
}