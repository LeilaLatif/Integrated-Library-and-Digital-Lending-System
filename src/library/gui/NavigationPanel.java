package library.gui;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.util.function.Consumer;

/** Displays the screen buttons and tells the frame which view the user selected. */
public class NavigationPanel extends JPanel {
    public NavigationPanel(Consumer<String> onNavigate) {
        setLayout(new GridLayout(0, 1, 4, 4));
        add(new JLabel("Library"));
        addNavigationButton("Dashboard", onNavigate);
        addNavigationButton("Catalog", onNavigate);
        addNavigationButton("Members", onNavigate);
        addNavigationButton("Circulation", onNavigate);
        addNavigationButton("Reservations", onNavigate);
    }

    private void addNavigationButton(String name, Consumer<String> onNavigate) {
        JButton button = new JButton(name);
        button.addActionListener(event -> onNavigate.accept(name));
        add(button);
    }
}