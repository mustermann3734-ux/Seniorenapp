package modell;

import javax.swing.*;

public class DenkSportUI extends JFrame {
    public DenkSportUI() {
        setTitle("Denksport Modul");
        setSize(400, 300);
        setLocationRelativeTo(null);
        add(new JLabel("Denksport-Spiele 🧠", SwingConstants.CENTER));
        setVisible(true);
    }
}
