package modell;

import javax.swing.*;

public class GesundheitUI extends JFrame {
    public GesundheitUI() {
        setTitle("Gesundheit Modul");
        setSize(400, 300);
        setLocationRelativeTo(null);
        add(new JLabel("Gesundheitsdaten ❤️", SwingConstants.CENTER));
        setVisible(true);
    }
}
