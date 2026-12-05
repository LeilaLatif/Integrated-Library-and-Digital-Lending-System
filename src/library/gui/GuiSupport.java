package library.gui;

import library.model.Loan;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.Component;

/** Shared helpers for tables, input checks, and user messages in the GUI. */
public final class GuiSupport {
    private GuiSupport() {
    }

    /** Creates a table model whose cells are read-only. */
    public static DefaultTableModel createTableModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    /** Adds common display settings to a data table. */
    public static JTable createTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        table.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        return table;
    }

    /** Reads a required text field and reports missing values as validation errors. */
    public static String requireText(JTextField field, String label) {
        String value = field.getText().strip();
        if (value.isEmpty()) {
            throw new IllegalArgumentException(label + " cannot be empty.");
        }
        return value;
    }

    /** Shows a useful message when a manager operation or input check fails. */
    public static void showError(Component parent, Exception exception) {
        String message = exception.getMessage();
        if (message == null || message.isBlank()) {
            message = "The operation could not be completed.";
        }
        JOptionPane.showMessageDialog(parent, message, "Please check your input", JOptionPane.ERROR_MESSAGE);
    }

    /** Shows a confirmation after a completed library operation. */
    public static void showSuccess(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Completed", JOptionPane.INFORMATION_MESSAGE);
    }

    /** Adds one loan to a table using the same columns on the dashboard and circulation screen. */
    public static void addLoanRow(DefaultTableModel model, Loan loan) {
        model.addRow(new Object[]{loan.getLoanId(), loan.getMember().getMemberName(), loan.getItem().getItemName(),
                loan.getDueDate(), loan.isOverdue() ? "Overdue" : "Active"});
    }
}