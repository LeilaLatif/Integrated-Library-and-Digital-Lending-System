package library.model;

public class Book extends LibraryItem{
    public Book(String itemId, String itemName, String author, int availableCopies) {
        super(itemId, itemName, author, availableCopies);
    }
    @Override
    public double calculateFine(int daysLate) {
        //validation to make sure positive days doesn't amount a fine
        if (daysLate < 0) {
            return 0;
        }
        return daysLate * 0.200; //each day is 200 visa
    }
}