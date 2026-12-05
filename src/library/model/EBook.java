package library.model;

public class EBook extends LibraryItem {
    public EBook(String itemId, String itemName, String author, int availableCopies) {
        super(itemId, itemName, author, availableCopies);
    }
    @Override
    public double calculateFine(int daysLate) {
        if  (daysLate < 0) {
            return 0;
        }
        return 0; //because there is no fine, it is simply taken from the user
    }
}
