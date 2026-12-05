package library.gui;

import library.model.Reservation;
import library.service.LibraryManager;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

/** Places reservations and displays the reservations already recorded by the manager. */
public class ReservationsPanel extends JPanel {
    private final LibraryManager manager;
    private final Runnable onChange;
    private final JTextField memberIdField = new JTextField();
    private final JTextField itemIdField = new JTextField();
    private final DefaultTableModel reservationModel = GuiSupport.createTableModel("Reservation ID", "Member", "Item", "Date");

    public ReservationsPanel(LibraryManager manager, Runnable onChange) {
        this.manager = manager;
        this.onChange = onChange;
        setLayout(new BorderLayout(8, 8));

        JPanel form = new JPanel(new GridLayout(1, 5, 6, 6));
        form.add(new JLabel("Member ID"));
        form.add(memberIdField);
        form.add(new JLabel("Item ID"));
        form.add(itemIdField);
        JButton reserveButton = new JButton("Place reservation");
        reserveButton.addActionListener(event -> reserveItem());
        form.add(reserveButton);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(GuiSupport.createTable(reservationModel)), BorderLayout.CENTER);
    }

    /** Refreshes the reservation rows from the manager. */
    public void refresh() {
        reservationModel.setRowCount(0);
        for (Reservation reservation : manager.getReservations()) {
            reservationModel.addRow(new Object[]{reservation.getReservationId(), reservation.getMember().getMemberName(),
                    reservation.getItem().getItemName(), reservation.getReservationDate()});
        }
    }

    private void reserveItem() {
        try {
            String memberId = GuiSupport.requireText(memberIdField, "Member ID");
            String itemId = GuiSupport.requireText(itemIdField, "Item ID");
            manager.reserveItem(memberId, itemId);
            onChange.run();
            memberIdField.setText("");
            itemIdField.setText("");
            GuiSupport.showSuccess(this, "Reservation placed for member " + memberId + ".");
        } catch (RuntimeException exception) {
            GuiSupport.showError(this, exception);
        }
    }
}