package library.gui;

import library.service.LibraryManager;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;

/** Main application window that connects navigation, status, and the library screens. */
public class LibraryMainFrame extends JFrame {
    private final CardLayout cardLayout = new CardLayout();
    private final JPanel screens = new JPanel(cardLayout);
    private final JLabel pageTitle = new JLabel("Dashboard");
    private final StatusPanel statusPanel = new StatusPanel();

    private final DashboardPanel dashboardPanel;
    private final CatalogPanel catalogPanel;
    private final MembersPanel membersPanel;
    private final CirculationPanel circulationPanel;
    private final ReservationsPanel reservationsPanel;

    public LibraryMainFrame(LibraryManager manager) {
        super("Integrated Library and Digital Lending System");
        dashboardPanel = new DashboardPanel(manager, statusPanel);
        catalogPanel = new CatalogPanel(manager);
        membersPanel = new MembersPanel(manager);
        circulationPanel = new CirculationPanel(manager, this::refreshAll);
        reservationsPanel = new ReservationsPanel(manager, this::refreshAll);

        screens.add(dashboardPanel, "Dashboard");
        screens.add(catalogPanel, "Catalog");
        screens.add(membersPanel, "Members");
        screens.add(circulationPanel, "Circulation");
        screens.add(reservationsPanel, "Reservations");

        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.add(new HeaderPanel(pageTitle, this::startInventoryScan), BorderLayout.NORTH);
        center.add(screens, BorderLayout.CENTER);

        JPanel content = new JPanel(new BorderLayout(8, 8));
        content.add(new NavigationPanel(this::showScreen), BorderLayout.WEST);
        content.add(center, BorderLayout.CENTER);
        content.add(statusPanel, BorderLayout.SOUTH);
        content.setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));

        setContentPane(content);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 720);
        setLocationRelativeTo(null);
        refreshAll();
    }

    /** Starts the dashboard's safe background scan over an inventory snapshot. */
    public void startInventoryScan() {
        dashboardPanel.startInventoryScan();
    }

    private void showScreen(String name) {
        pageTitle.setText(name);
        cardLayout.show(screens, name);
        if ("Dashboard".equals(name)) {
            dashboardPanel.refresh();
        }
    }

    private void refreshAll() {
        catalogPanel.refresh();
        membersPanel.refresh();
        dashboardPanel.refresh();
        circulationPanel.refresh();
        reservationsPanel.refresh();
    }
}