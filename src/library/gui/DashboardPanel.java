package library.gui;

import library.model.LibraryItem;
import library.model.Loan;
import library.service.LibraryManager;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;

/** Shows library totals and active loans, and owns the inventory progress simulation. */
public class DashboardPanel extends JPanel {
    private final LibraryManager manager;
    private final StatusPanel statusPanel;
    private final JLabel itemCount = new JLabel("0");
    private final JLabel memberCount = new JLabel("0");
    private final JLabel activeLoanCount = new JLabel("0");
    private final JLabel overdueCount = new JLabel("0");
    private final DefaultTableModel loanModel = GuiSupport.createTableModel("Loan ID", "Member", "Item", "Due date", "Status");
    private SwingWorker<Integer, Integer> inventoryWorker;

    public DashboardPanel(LibraryManager manager, StatusPanel statusPanel) {
        this.manager = manager;
        this.statusPanel = statusPanel;
        setLayout(new BorderLayout(8, 8));

        JPanel totals = new JPanel(new GridLayout(1, 4, 8, 8));
        totals.add(createMetric("Catalog titles", itemCount));
        totals.add(createMetric("Members", memberCount));
        totals.add(createMetric("Active loans", activeLoanCount));
        totals.add(createMetric("Overdue loans", overdueCount));
        add(totals, BorderLayout.NORTH);

        JTable loans = GuiSupport.createTable(loanModel);
        add(new JScrollPane(loans), BorderLayout.CENTER);
        add(new JLabel("Inventory scanning runs in the background using a copied snapshot."), BorderLayout.SOUTH);
    }

    /** Refreshes counts and active-loan rows from the manager. */
    public void refresh() {
        itemCount.setText(String.valueOf(manager.getItems().size()));
        memberCount.setText(String.valueOf(manager.getMembers().size()));
        List<Loan> loans = manager.getActiveLoans();
        activeLoanCount.setText(String.valueOf(loans.size()));
        overdueCount.setText(String.valueOf(manager.getOverdueCount()));
        loanModel.setRowCount(0);
        for (Loan loan : loans) {
            GuiSupport.addLoanRow(loanModel, loan);
        }
    }

    /** Copies inventory values on the UI thread, then scans the copy in a SwingWorker. */
    public void startInventoryScan() {
        if (inventoryWorker != null && !inventoryWorker.isDone()) {
            return;
        }

        List<Integer> snapshot = new ArrayList<>();
        for (LibraryItem item : manager.getItems()) {
            snapshot.add(item.getAvailableCopies());
        }
        statusPanel.setProgress(0);
        statusPanel.setStatus("Scanning inventory in the background...");

        inventoryWorker = new SwingWorker<Integer, Integer>() {
            @Override
            protected Integer doInBackground() throws Exception {
                int availableCopies = 0;
                if (snapshot.isEmpty()) {
                    publish(100);
                }
                for (int index = 0; index < snapshot.size(); index++) {
                    availableCopies += snapshot.get(index);
                    publish((index + 1) * 100 / snapshot.size());
                    Thread.sleep(35);
                }
                return availableCopies;
            }

            @Override
            protected void process(List<Integer> progressUpdates) {
                int progress = progressUpdates.get(progressUpdates.size() - 1);
                statusPanel.setProgress(progress);
                statusPanel.setStatus("Scanning inventory... " + progress + "%");
            }

            @Override
            protected void done() {
                try {
                    statusPanel.setProgress(100);
                    statusPanel.setStatus("Inventory scan complete: " + snapshot.size() + " titles, " + get() + " available copies.");
                } catch (Exception exception) {
                    statusPanel.setStatus("Inventory scan could not be completed.");
                    GuiSupport.showError(DashboardPanel.this, exception);
                }
            }
        };
        inventoryWorker.execute();
    }

    private JPanel createMetric(String title, JLabel value) {
        JPanel metric = new JPanel(new GridLayout(2, 1));
        metric.add(new JLabel(title));
        metric.add(value);
        return metric;
    }
}