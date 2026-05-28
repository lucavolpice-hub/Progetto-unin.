package gui;

import controller.Controller;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FitnessGUI extends JFrame {
    // Questi nomi corrispondono ai "field name" che hai impostato nel designer!
    private JPanel mainPanel;
    private JTextField txtNome;
    private JButton btnRegistra;
    private JButton mensileButton;
    private JButton aIngressiButton;

    private Controller controller;

    public FitnessGUI(Controller controller) {
        this.controller = controller;

        // Impostazioni della finestra
        setContentPane(mainPanel);
        setTitle("Gestione Fitness Club");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centra la finestra nello schermo

        // Cosa succede quando l'utente clicca il bottone "Registra"
        btnRegistra.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // 1. Legge il nome scritto nella casella
                String nomeInserito = txtNome.getText();

                // 2. Passa il nome al Controller per salvarlo
                controller.registraUtente(nomeInserito);

                // 3. Mostra un messaggio di conferma (Pop-up)
                JOptionPane.showMessageDialog(mainPanel, "Utente " + nomeInserito + " registrato con successo!");

                // 4. Svuota la casella di testo per il prossimo inserimento
                txtNome.setText("");
            }
        });
    }
}