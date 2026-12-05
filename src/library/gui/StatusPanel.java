package library.gui;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import java.awt.BorderLayout;

/** Holds the status text and progress indicator shared with the background inventory scan. */
public class StatusPanel extends JPanel {
    private final JLabel statusLabel = new JLabel("Ready");
    private final JProgressBar progressBar = new JProgressBar(0, 100);

    public StatusPanel() {
        setLayout(new BorderLayout(10, 0));
        progressBar.setStringPainted(true);
        add(statusLabel, BorderLayout.CENTER);
        add(progressBar, BorderLayout.EAST);
    }

    public void setStatus(String status) {
        statusLabel.setText(status);
    }

    public void setProgress(int progress) {
        progressBar.setValue(progress);
    }
}