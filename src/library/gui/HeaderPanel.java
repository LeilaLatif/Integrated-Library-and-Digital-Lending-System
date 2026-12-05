package library.gui;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;

/** Shows the current screen title and the button that starts an inventory scan. */
public class HeaderPanel extends JPanel {
    public HeaderPanel(JLabel pageTitle, Runnable onScan) {
        setLayout(new BorderLayout());
        add(pageTitle, BorderLayout.WEST);

        JButton scanButton = new JButton("Run inventory scan");
        scanButton.addActionListener(event -> onScan.run());
        add(scanButton, BorderLayout.EAST);
    }
}