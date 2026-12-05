package library.model;
//this is the abstract superclass for Book and EBook. abstract classes are used for generic classes not to be supported on their own
//its abstract because it will only be used as a reference variable, not on its own.
//it forces subclasses to implement it. allows runtime polymorphism
public abstract class LibraryItem {
    private String itemId;
    private String itemName;
    private String author;
    private int availableCopies;

    public void setAvailableCopies(int availableCopies) {
        if (availableCopies < 0) {
            throw new IllegalArgumentException("Available copies cannot be less than zero");
        }
        // no else statement is needed because the exception terminates the method and never reaches next line
        this.availableCopies = availableCopies;
    }
//exceptions that should be here are null, black, below 0..., but business-rule exceptions like student cant have more than 3 books is in LibraryManager
    public LibraryItem(String itemId, String itemName, String author, int availableCopies) {
        if (itemId == null||itemId.isBlank()) {
            throw new IllegalArgumentException("Item ID cannot be empty");
        }
        this.itemId = itemId;
        if (itemName==null||itemName.isBlank()) {
            throw new IllegalArgumentException("Item name cannot be empty");
        }
        this.itemName = itemName;
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be empty");
        }
        this.author = author;
        setAvailableCopies(availableCopies); //setter is needed to reduce/increase copies if on loan or borrowed
    }

    public String getItemId() {
        return itemId;
    }
    public String getItemName() {
        return itemName;
    }
    public String getAuthor() {
        return author;
    }
    public int getAvailableCopies() {
        return availableCopies;
    }
    //abstract method thus it's not implemented in superclass but subclasses implement it
    //a superclass abstract method is enforced on the subclasses
    public abstract double calculateFine(int daysLate);
}
