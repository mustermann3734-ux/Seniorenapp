package modell;
import javax.swing.*;
public class MusicUI extends JFrame {
    public MusicUI() {
        setTitle("Musik Modul");
        setSize(400, 300);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Hier könnte deine Musik-Funktion stehen 🎵", SwingConstants.CENTER);
        add(label);

        setVisible(true);
    }
}
