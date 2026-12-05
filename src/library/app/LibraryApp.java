package library.app;

import library.gui.LibraryMainFrame;
import library.service.LibraryManager;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities; //methods to support GUI thread

public class LibraryApp {
    public static void main(String[] args) {
        //invokeLater() schedules code inside it to run on EDT so its safe
        //() -> { ... } is a lambda expression to represent the code will be executed later by invokeLater()
        SwingUtilities.invokeLater(() -> {
            try {
                LibraryManager manager = new LibraryManager();
                manager.initializeSeedData(); //initializes the members(student,staff) and libraryitems(book,ebook)

                LibraryMainFrame gui = new LibraryMainFrame(manager);
                gui.setVisible(true);
                gui.startInventoryScan();
            } catch (RuntimeException exception) {
                JOptionPane.showMessageDialog(null, exception.getMessage(), "Unable to start library", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}