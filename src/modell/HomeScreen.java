package modell;
import javax.swing.*;
import java.awt.*;

public class HomeScreen extends JFrame {
    public HomeScreen() {
        setTitle("SeniorenApp - Startseite");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // Layout für die Buttons
        setLayout(new GridLayout(2, 4, 20, 20));

        // Buttons erstellen
        JButton musikButton = createButton("Musik");
        JButton chatButton = createButton("Chat");
        JButton kalenderButton = createButton("Kalender");
        JButton notrufButton = createButton("Notruf");
        JButton sportButton = createButton("Sport");
        JButton denksportButton = createButton("Denksport");
        JButton gesundheitButton = createButton("Gesundheit");

        // Buttons zum Frame hinzufügen
        add(musikButton);
        add(chatButton);
        add(kalenderButton);
        add(notrufButton);
        add(sportButton);
        add(denksportButton);
        add(gesundheitButton);

        // Aktionen
        musikButton.addActionListener(e -> openModule("Musik"));
        chatButton.addActionListener(e -> openModule("Chat"));
        kalenderButton.addActionListener(e -> openModule("Kalender"));
        notrufButton.addActionListener(e -> openModule("Notruf"));
        sportButton.addActionListener(e -> openModule("Sport"));
        denksportButton.addActionListener(e -> openModule("Denksport"));
        gesundheitButton.addActionListener(e -> openModule("Gesundheit"));
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setPreferredSize(new Dimension(150, 150));
        return button;
    }

    private void openModule(String name) {
        JOptionPane.showMessageDialog(this,
                name + " Modul öffnen (hier kommt später die Funktion rein).");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new HomeScreen().setVisible(true);
        });
    }
}
