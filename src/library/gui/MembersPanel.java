package library.gui;

import library.model.Loan;
import library.model.Member;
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
import java.util.List;

/** Lists members and lets staff display the selected member's borrowing history. */
public class MembersPanel extends JPanel {
    private final LibraryManager manager;
    private final DefaultTableModel memberModel = GuiSupport.createTableModel("ID", "Member", "Type", "Borrow limit", "Active loans");
    private final DefaultTableModel historyModel = GuiSupport.createTableModel("Loan ID", "Item", "Borrowed", "Due date", "Status");
    private final JTextField memberIdField = new JTextField();

    public MembersPanel(LibraryManager manager) {
        this.manager = manager;
        setLayout(new GridLayout(2, 1, 8, 8));

        JTable members = GuiSupport.createTable(memberModel);
        members.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting() && members.getSelectedRow() >= 0) {
                memberIdField.setText(String.valueOf(memberModel.getValueAt(members.getSelectedRow(), 0)));
            }
        });
        add(new JScrollPane(members));

        JPanel historyPanel = new JPanel(new BorderLayout(6, 6));
        JPanel historyControls = new JPanel(new GridLayout(1, 3, 6, 6));
        historyControls.add(new JLabel("Member ID"));
        historyControls.add(memberIdField);
        JButton historyButton = new JButton("View history");
        historyButton.addActionListener(event -> showHistory());
        memberIdField.addActionListener(event -> showHistory());
        historyControls.add(historyButton);
        historyPanel.add(historyControls, BorderLayout.NORTH);
        historyPanel.add(new JScrollPane(GuiSupport.createTable(historyModel)), BorderLayout.CENTER);
        add(historyPanel);
    }

    /** Updates the member list and each member's number of active loans. */
    public void refresh() {
        memberModel.setRowCount(0);
        List<Loan> activeLoans = manager.getActiveLoans();
        for (Member member : manager.getMembers()) {
            int memberLoanCount = 0;
            for (Loan loan : activeLoans) {
                if (loan.getMember().getMemberId().equals(member.getMemberId())) {
                    memberLoanCount++;
                }
            }
            memberModel.addRow(new Object[]{member.getMemberId(), member.getMemberName(), member.getClass().getSimpleName(),
                    member.getBorrowLimit(), memberLoanCount});
        }
    }


    private void showHistory() {
        try {
            String memberId = GuiSupport.requireText(memberIdField, "Member ID");
            if (manager.findMemberById(memberId) == null) {
                throw new IllegalArgumentException("Member ID " + memberId + " was not found.");
            }
            historyModel.setRowCount(0);
            for (Loan loan : manager.getBorrowHistory(memberId)) {
                historyModel.addRow(new Object[]{loan.getLoanId(), loan.getItem().getItemName(), loan.getBorrowDate(),
                        loan.getDueDate(), loan.isOverdue() ? "Overdue" : "Active"});
            }
        } catch (RuntimeException exception) {
            GuiSupport.showError(this, exception);
        }
    }
}