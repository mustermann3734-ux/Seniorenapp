package modell;

import javax.swing.*;

public class KalenderUI extends JFrame {
    public KalenderUI() {
        setTitle("Kalender Modul");
        setSize(400, 300);
        setLocationRelativeTo(null);
        add(new JLabel("Kalender kommt hier rein 📅", SwingConstants.CENTER));
        setVisible(true);
    }
}
