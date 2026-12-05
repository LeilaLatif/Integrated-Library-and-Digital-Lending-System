package library.gui;

import library.model.Loan;
import library.service.LibraryManager;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

/** Provides borrowing, returning, and renewal forms with a table of active loans. */
public class CirculationPanel extends JPanel {
    private final LibraryManager manager;
    private final Runnable onChange;
    private final DefaultTableModel loanModel = GuiSupport.createTableModel("Loan ID", "Member", "Item", "Due date", "Status");

    public CirculationPanel(LibraryManager manager, Runnable onChange) {
        this.manager = manager;
        this.onChange = onChange;
        setLayout(new BorderLayout(8, 8));

        JPanel forms = new JPanel(new GridLayout(1, 3, 8, 8));
        forms.add(createBorrowForm());
        forms.add(createReturnForm());
        forms.add(createRenewForm());
        add(forms, BorderLayout.NORTH);
        add(new JScrollPane(GuiSupport.createTable(loanModel)), BorderLayout.CENTER);
    }

    /** Refreshes the list of loans that can still be returned or renewed. */
    public void refresh() {
        loanModel.setRowCount(0);
        for (Loan loan : manager.getActiveLoans()) {
            GuiSupport.addLoanRow(loanModel, loan);
        }
    }

    private JPanel createBorrowForm() {
        JPanel form = new JPanel(new GridLayout(0, 1, 4, 4));
        JTextField memberId = new JTextField();
        JTextField itemId = new JTextField();
        form.add(new JLabel("Borrow an item"));
        form.add(new JLabel("Member ID"));
        form.add(memberId);
        form.add(new JLabel("Item ID"));
        form.add(itemId);
        JButton button = new JButton("Borrow");
        button.addActionListener(event -> borrowItem(memberId, itemId));
        form.add(button);
        return form;
    }

    private JPanel createReturnForm() {
        JPanel form = new JPanel(new GridLayout(0, 1, 4, 4));
        JTextField loanId = new JTextField();
        form.add(new JLabel("Return an item"));
        form.add(new JLabel("Loan ID"));
        form.add(loanId);
        JButton button = new JButton("Return");
        button.addActionListener(event -> returnItem(loanId));
        form.add(button);
        return form;
    }

    private JPanel createRenewForm() {
        JPanel form = new JPanel(new GridLayout(0, 1, 4, 4));
        JTextField loanId = new JTextField();
        form.add(new JLabel("Renew a loan"));
        form.add(new JLabel("Loan ID"));
        form.add(loanId);
        JButton button = new JButton("Renew");
        button.addActionListener(event -> renewLoan(loanId));
        form.add(button);
        return form;
    }

    private void borrowItem(JTextField memberField, JTextField itemField) {
        try {
            String memberId = GuiSupport.requireText(memberField, "Member ID");
            String itemId = GuiSupport.requireText(itemField, "Item ID");
            Loan loan = manager.borrowItem(memberId, itemId);
            onChange.run();
            memberField.setText("");
            itemField.setText("");
            GuiSupport.showSuccess(this, "Loan " + loan.getLoanId() + " created. Due date: " + loan.getDueDate() + ".");
        } catch (RuntimeException exception) {
            GuiSupport.showError(this, exception);
        }
    }

    private void returnItem(JTextField loanField) {
        try {
            String loanId = GuiSupport.requireText(loanField, "Loan ID");
            double fine = manager.returnItem(loanId);
            onChange.run();
            loanField.setText("");
            GuiSupport.showSuccess(this, String.format("Item returned. Fine: %.3f", fine));
        } catch (RuntimeException exception) {
            GuiSupport.showError(this, exception);
        }
    }

    private void renewLoan(JTextField loanField) {
        try {
            String loanId = GuiSupport.requireText(loanField, "Loan ID");
            manager.renewLoan(loanId);
            Loan loan = manager.findLoanById(loanId);
            onChange.run();
            loanField.setText("");
            GuiSupport.showSuccess(this, "Loan " + loanId + " renewed. New due date: " + loan.getDueDate() + ".");
        } catch (RuntimeException exception) {
            GuiSupport.showError(this, exception);
        }
    }
}