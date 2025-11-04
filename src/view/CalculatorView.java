package view;

import javax.swing.*;
import java.awt.*;

public class CalculatorView extends JFrame {

    public JTextField display = new JTextField();
    public JTextArea historyArea = new JTextArea(5, 20);

    public JButton[] digitButtons = new JButton[10];
    public JButton addButton = new JButton("+");
    public JButton subButton = new JButton("-");
    public JButton mulButton = new JButton("*");
    public JButton divButton = new JButton("/");
    public JButton eqButton = new JButton("=");
    public JButton clrButton = new JButton("C");
    public JButton ceButton = new JButton("CE");

    public CalculatorView() {
        setTitle("Calculatrice Pro avec Historique");
        setSize(400, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Champ d'affichage principal
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(SwingConstants.RIGHT);

        // Zone d’historique
        historyArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(historyArea);

        // Panneau de boutons
        JPanel buttonPanel = new JPanel(new GridLayout(5, 4, 5, 5));
        Font btnFont = new Font("Arial", Font.BOLD, 20);

        // Boutons numériques
        for (int i = 0; i <= 9; i++) {
            digitButtons[i] = new JButton(String.valueOf(i));
            digitButtons[i].setFont(btnFont);
        }

        // Placement des boutons
        buttonPanel.add(digitButtons[7]);
        buttonPanel.add(digitButtons[8]);
        buttonPanel.add(digitButtons[9]);
        buttonPanel.add(divButton);

        buttonPanel.add(digitButtons[4]);
        buttonPanel.add(digitButtons[5]);
        buttonPanel.add(digitButtons[6]);
        buttonPanel.add(mulButton);

        buttonPanel.add(digitButtons[1]);
        buttonPanel.add(digitButtons[2]);
        buttonPanel.add(digitButtons[3]);
        buttonPanel.add(subButton);

        buttonPanel.add(clrButton);
        buttonPanel.add(digitButtons[0]);
        buttonPanel.add(eqButton);
        buttonPanel.add(addButton);

        // Ligne supplémentaire avec historique + CE
        buttonPanel.add(new JLabel("Historique:"));
        buttonPanel.add(new JLabel());
        buttonPanel.add(ceButton);
        buttonPanel.add(new JLabel());

        // Layout principal
        setLayout(new BorderLayout(10, 10));
        add(display, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        setVisible(true);
    }
}
