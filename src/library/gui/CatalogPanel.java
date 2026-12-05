package library.gui;

import library.model.EBook;
import library.model.LibraryItem;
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

/** Displays the collection and lets users search it by title. */
public class CatalogPanel extends JPanel {
    private final LibraryManager manager;
    private final JTextField searchField = new JTextField();
    private final DefaultTableModel tableModel = GuiSupport.createTableModel("ID", "Format", "Title", "Author", "Available");

    public CatalogPanel(LibraryManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout(8, 8));

        JPanel search = new JPanel(new GridLayout(1, 3, 6, 6));
        search.add(new JLabel("Search title"));
        search.add(searchField);
        JButton searchButton = new JButton("Search");
        searchButton.addActionListener(event -> searchItems());
        searchField.addActionListener(event -> searchItems());
        search.add(searchButton);
        add(search, BorderLayout.NORTH);
        add(new JScrollPane(GuiSupport.createTable(tableModel)), BorderLayout.CENTER);
    }

    /** Shows all collection items when the frame refreshes. */
    public void refresh() {
        showItems(manager.getItems());
    }

    private void searchItems() {
        try {
            String keyword = searchField.getText().strip();
            List<LibraryItem> results = keyword.isEmpty() ? manager.getItems() : manager.searchItems(keyword);
            showItems(results);
        } catch (RuntimeException exception) {
            GuiSupport.showError(this, exception);
        }
    }

    private void showItems(List<LibraryItem> items) {
        tableModel.setRowCount(0);
        for (LibraryItem item : items) {
            String format = item instanceof EBook ? "E-book" : "Book";
            tableModel.addRow(new Object[]{item.getItemId(), format, item.getItemName(), item.getAuthor(), item.getAvailableCopies()});
        }
    }
}