package modell;

import javax.swing.*;

public class NotrufUI extends JFrame{
    public NotrufUI() {
        setTitle("Notruf Modul");
        setSize(400, 300);
        setLocationRelativeTo(null);
        add(new JLabel("Notruf-Funktion 🚨", SwingConstants.CENTER));
        setVisible(true);
    }
}
