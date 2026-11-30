package transactions;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

public class LoanManagementPanel extends JPanel {

    private final LoanManager loanManager;
    private final FineCalculator fineCalculator =
            new FineCalculator();

    private final JTextField memberField = new JTextField();
    private final JTextField itemField = new JTextField();
    private final JTextField loanField = new JTextField();

    private final JSpinner borrowingLimit =
            new JSpinner(new SpinnerNumberModel(3, 1, 100, 1));

    private final JSpinner loanPeriod =
            new JSpinner(new SpinnerNumberModel(14, 1, 365, 1));

    private final JSpinner extraDays =
            new JSpinner(new SpinnerNumberModel(7, 1, 365, 1));

    private final JSpinner maxRenewals =
            new JSpinner(new SpinnerNumberModel(2, 0, 100, 1));

    private final JCheckBox availableBox =
            new JCheckBox("Item Available", true);

    private final JCheckBox reservationBox =
            new JCheckBox("Has Reservation", false);

    private final JLabel messageLabel =
            new JLabel("Ready");

    private final DefaultTableModel tableModel =
            new DefaultTableModel(
                    new String[]{
                            "Loan ID",
                            "Member ID",
                            "Item ID",
                            "Borrow Date",
                            "Due Date",
                            "Return Date",
                            "Status",
                            "Renewals",
                            "Fine (OMR)"
                    }, 0) {

                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    private final JTable loanTable = new JTable(tableModel);

    public LoanManagementPanel() {
        this(new LoanManager());
    }

    public LoanManagementPanel(LoanManager loanManager) {

        this.loanManager = loanManager;

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(240, 244, 248));

        setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        JLabel title = new JLabel(
                "Library Loan Management System");

        title.setFont(new Font(
                "SansSerif", Font.BOLD, 25));

        title.setForeground(new Color(25, 55, 85));

        JPanel formPanel = new JPanel(
                new GridLayout(0, 2, 10, 10));

        formPanel.setBorder(
                BorderFactory.createTitledBorder(
                        "Transaction Details"));

        formPanel.add(new JLabel("Member ID:"));
        formPanel.add(memberField);

        formPanel.add(new JLabel("Item ID:"));
        formPanel.add(itemField);

        formPanel.add(new JLabel("Loan ID:"));
        formPanel.add(loanField);

        formPanel.add(new JLabel("Borrowing Limit:"));
        formPanel.add(borrowingLimit);

        formPanel.add(new JLabel("Loan Period (Days):"));
        formPanel.add(loanPeriod);

        formPanel.add(new JLabel("Renewal Days:"));
        formPanel.add(extraDays);

        formPanel.add(new JLabel("Maximum Renewals:"));
        formPanel.add(maxRenewals);

        formPanel.add(availableBox);
        formPanel.add(reservationBox);

        JPanel buttonPanel = new JPanel(
                new GridLayout(0, 3, 8, 8));

        buttonPanel.add(createButton(
                "Borrow Item", this::borrowItem));

        buttonPanel.add(createButton(
                "Return Item", this::returnItem));

        buttonPanel.add(createButton(
                "Renew Loan", this::renewItem));

        buttonPanel.add(createButton(
                "All Loans", () ->
                        refreshTable(
                                loanManager.getAllLoans())));

        buttonPanel.add(createButton(
                "Active Loans", () ->
                        refreshTable(
                                loanManager.getActiveLoans())));

        buttonPanel.add(createButton(
                "Overdue Loans", () ->
                        refreshTable(
                                loanManager.getOverdueLoans())));

        buttonPanel.add(createButton(
                "Calculate Fine", this::calculateFine));

        buttonPanel.add(createButton(
                "Clear Fields", this::clearFields));

        buttonPanel.add(createButton(
                "Refresh", this::refreshAllLoans));

        JPanel topPanel = new JPanel(
                new BorderLayout(10, 10));

        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        loanTable.setRowHeight(27);
        loanTable.setAutoCreateRowSorter(true);
        loanTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF);

        loanTable.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12));

        loanTable.getTableHeader().setReorderingAllowed(false);

        loanTable.getColumnModel()
                .getColumn(0).setPreferredWidth(280);

        for (int i = 1; i < loanTable.getColumnCount(); i++) {
            loanTable.getColumnModel()
                    .getColumn(i).setPreferredWidth(110);
        }

        loanTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        loanTable.getSelectionModel()
                .addListSelectionListener(event -> {

                    if (!event.getValueIsAdjusting()) {

                        int row = loanTable.getSelectedRow();

                        if (row >= 0) {

                            int modelRow =
                                    loanTable.convertRowIndexToModel(row);

                            loanField.setText(
                                    tableModel.getValueAt(
                                            modelRow, 0).toString());

                            memberField.setText(
                                    tableModel.getValueAt(
                                            modelRow, 1).toString());

                            itemField.setText(
                                    tableModel.getValueAt(
                                            modelRow, 2).toString());
                        }
                    }
                });

        JScrollPane scrollPane =
                new JScrollPane(loanTable);

        messageLabel.setFont(
                new Font("SansSerif", Font.BOLD, 13));

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(messageLabel, BorderLayout.SOUTH);

        refreshAllLoans();
    }

    private JButton createButton(
            String text, Runnable action) {

        JButton button = new JButton(text);

        button.setBackground(new Color(35, 90, 140));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);

        button.setFont(
                new Font("SansSerif", Font.BOLD, 12));

        button.addActionListener(e -> {

            try {
                action.run();

            } catch (RuntimeException ex) {
                showError(ex.getMessage());
            }
        });

        return button;
    }

    private void borrowItem() {

        Loan loan = loanManager.borrowItem(
                memberField.getText().trim(),
                itemField.getText().trim(),
                availableBox.isSelected(),
                (Integer) borrowingLimit.getValue(),
                (Integer) loanPeriod.getValue()
        );

        refreshAllLoans();

        loanField.setText(loan.getLoanId());

        showSuccess(
                "Borrowing successful!\n"
                        + "Loan ID: " + loan.getLoanId()
                        + "\nDue Date: " + loan.getDueDate());
    }

    private void returnItem() {

        String loanId = loanField.getText().trim();

        double fine = loanManager.returnItem(loanId);

        refreshAllLoans();

        showSuccess(
                "Return successful!\nFine: "
                        + formatFine(fine) + " OMR");
    }

    private void renewItem() {

        String loanId = loanField.getText().trim();

        loanManager.renewItem(
                loanId,
                (Integer) extraDays.getValue(),
                (Integer) maxRenewals.getValue(),
                reservationBox.isSelected()
        );

        Loan loan = loanManager.findLoanById(loanId);

        refreshAllLoans();

        showSuccess(
                "Renewal successful!\nNew Due Date: "
                        + loan.getDueDate());
    }

    private void calculateFine() {

        Loan loan = loanManager.findLoanById(
                loanField.getText().trim());

        if (loan == null) {
            throw new IllegalArgumentException(
                    "Loan not found.");
        }

        LocalDate calculationDate =
                loan.getReturnDate() == null
                        ? LocalDate.now()
                        : loan.getReturnDate();

        long overdueDays =
                fineCalculator.calculateOverdueDays(
                        loan.getDueDate(),
                        calculationDate);

        double fine =
                fineCalculator.calculateFine(
                        loan.getDueDate(),
                        calculationDate);

        JOptionPane.showMessageDialog(
                this,
                "Overdue Days: " + overdueDays
                        + "\nFine: "
                        + formatFine(fine) + " OMR",
                "Fine Calculation",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshAllLoans() {

        refreshTable(loanManager.getAllLoans());
    }

    private void refreshTable(List<Loan> loans) {

        loanManager.updateLoanStatuses();

        tableModel.setRowCount(0);

        for (Loan loan : loans) {

            LocalDate calculationDate =
                    loan.getReturnDate() == null
                            ? LocalDate.now()
                            : loan.getReturnDate();

            double fine =
                    fineCalculator.calculateFine(
                            loan.getDueDate(),
                            calculationDate);

            tableModel.addRow(new Object[]{
                    loan.getLoanId(),
                    loan.getMemberId(),
                    loan.getItemId(),
                    loan.getBorrowDate(),
                    loan.getDueDate(),
                    loan.getReturnDate() == null
                            ? "-" : loan.getReturnDate(),
                    loan.getStatus(),
                    loan.getRenewalCount(),
                    formatFine(fine)
            });
        }

        messageLabel.setForeground(
                new Color(25, 55, 85));

        messageLabel.setText(
                "Displayed Loans: " + loans.size());
    }

    private void clearFields() {

        memberField.setText("");
        itemField.setText("");
        loanField.setText("");

        borrowingLimit.setValue(3);
        loanPeriod.setValue(14);
        extraDays.setValue(7);
        maxRenewals.setValue(2);

        availableBox.setSelected(true);
        reservationBox.setSelected(false);

        loanTable.clearSelection();

        messageLabel.setForeground(Color.DARK_GRAY);
        messageLabel.setText("Fields cleared.");
    }

    private String formatFine(double fine) {

        return String.format(Locale.US, "%.3f", fine);
    }

    private void showSuccess(String message) {

        messageLabel.setForeground(
                new Color(0, 130, 70));

        messageLabel.setText(
                message.replace('\n', ' '));

        JOptionPane.showMessageDialog(
                this,
                message,
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(String message) {

        messageLabel.setForeground(Color.RED);
        messageLabel.setText(message);

        JOptionPane.showMessageDialog(
                this,
                message,
                "Transaction Error",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame(
                    "Library Loan Management");

            frame.setDefaultCloseOperation(
                    JFrame.EXIT_ON_CLOSE);

            frame.setContentPane(
                    new LoanManagementPanel());

            frame.setSize(1150, 800);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}