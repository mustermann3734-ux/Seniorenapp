package modell;

import javax.swing.*;

public class ChatUI extends JFrame {
    public ChatUI() {
        setTitle("Chat Modul");
        setSize(400, 300);
        setLocationRelativeTo(null);
        add(new JLabel("Chat-Funktion kommt hier rein 💬", SwingConstants.CENTER));
        setVisible(true);
    }
}
