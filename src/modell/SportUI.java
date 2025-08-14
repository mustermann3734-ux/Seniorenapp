package modell;

import javax.swing.*;

public class SportUI extends JFrame {
    public SportUI() {
        setTitle("Sport Modul");
        setSize(400, 300);
        setLocationRelativeTo(null);
        add(new JLabel("Sport-Übungen 🏋", SwingConstants.CENTER));
        setVisible(true);
    }
}
