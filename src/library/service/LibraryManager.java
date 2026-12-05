package library.service;
import library.model.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class LibraryManager {
    private ArrayList<LibraryItem> items;//runtime polymorphism as books and ebooks can be here
    private ArrayList<Member> members;
    private ArrayList<Loan> loans;
    private ArrayList<Reservation> reservations;

    //                          (PART 1) Constructor to initialize arrays

    //we don't write them in the arguments because we don't want already created arrays to set as the arrays
    //in the class. we want to create the arrays. so by calling the constructor the arrays are created.
    public LibraryManager() {
        items = new ArrayList<>();
        members = new ArrayList<>();
        loans = new ArrayList<>();
        reservations = new ArrayList<>();
    }

    //                          (PART 2) 14 Operators enabling functionality

    public Loan borrowItem(String memberId, String itemId) {
        //(1) looking for and validating member and item
        Member member = findMemberById(memberId); //method will return null if not found
        if (member == null) {
            throw new IllegalArgumentException("Member ID " + memberId + " was not found.");
        }
        LibraryItem item = findItemById(itemId); //method will return null if not found
        if (item == null) {
            throw new IllegalArgumentException("Library item ID " + itemId + " was not found: ");
        }
        //(2) business rule: validation that there are available copies
        if (item.getAvailableCopies() <= 0) {
            throw new IllegalStateException(item.getItemName() + " is not available, 0 copies left.");
        }
        //(3) checking how many loans the member has active
        int activeLoans = 0;
        for (Loan loan : loans) {
            //getMember() returns member from loan - getMemberId returns id from member// memberId is the argument
            //!loan.getReturned means its false so if item in loan has not been returned yet
            if (loan.getMember().getMemberId().equals(memberId) && !loan.getReturned()) {
                activeLoans++;
            }
        }
        // (4) business rule: validation activeLoans is less than the member's borrowing limit
        if (activeLoans >= member.getBorrowLimit()) {
            throw new IllegalStateException("Member "  + member.getMemberName() + " has reached the borrowing limit: ");
        }
        //(5) creating the loan after validation and business rules satisfied
        Loan loan = new Loan( String.format("L%03d", loans.size() + 1), member, item, false);
        //(6) decreasing available copies of item and adding loan created to the arrayList
        item.setAvailableCopies(item.getAvailableCopies() - 1); //item is known because of line findItemById(...)
        loans.add(loan);
        return loan;
    }
    public double returnItem(String loanId) { //returns fine
        //(1) validating loan
        Loan loan = findLoanById(loanId);
        if (loan == null) {
            throw new IllegalArgumentException("Loan " + loanId + " not found");
        }
        //(2) business rule: cant return an item if its already returned
        if (loan.getReturned()) {
            throw new IllegalArgumentException("Item " + loan.getItem().getItemName() + " has already been returned.");
        }
        //(3) business rule: fine. loan gets the item to calculate fine with the method to calculate days late
        double fine = loan.getItem().calculateFine(loan.calculateDaysLate());
        //(4) default false is set to true and thereof availableCopies of item + 1
        loan.setReturned(true);
        loan.getItem().setAvailableCopies(loan.getItem().getAvailableCopies() + 1);
        return fine;
    }
    public void renewLoan(String loanId) {
        Loan loan = findLoanById(loanId);
        //(1) validating loan not null and business rules: can renew if returned or overdue
        if (loan == null) {
            throw new IllegalArgumentException("Loan " + loanId + " not found");
        }
        if (loan.getReturned()) {
            throw new IllegalArgumentException("Loan " + loanId + " has already been returned. Unavailable for renewal.");
        }
        if (loan.isOverdue()) {
            throw new IllegalArgumentException("Loan is overdue. Unavailable for renewal.");
        }
        //(2) if validated, renew
        loan.setDueDate(loan.getDueDate().plusDays(loan.getMember().getLoanDuration()));
    }
    public void reserveItem(String memberId, String itemId) {
        //(1) validating memberid and itemid
        Member member = findMemberById(memberId);
        if (member == null) {
            throw new IllegalArgumentException("Member ID " + memberId + " was not found.");
        }
        LibraryItem item = findItemById(itemId);
        if (item == null) {
            throw new IllegalArgumentException("Library item ID " + itemId + " was not found.");
        }
        if (item.getAvailableCopies() > 0) {
            throw new IllegalStateException(item.getItemName() + " still has " + item.getAvailableCopies() + " copies available.");
        }
        //(2) creating new reservation for an item and adding it to the arraylist
        Reservation reservation = new Reservation(String.format("R%03d", reservations.size() + 1), member, item, LocalDate.now());
        reservations.add(reservation);
    }
    public ArrayList<Loan> getBorrowHistory(String memberId) {
        ArrayList<Loan> history = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.getMember().getMemberId().equals(memberId)) {
                history.add(loan);
            }
        }
        return history;
    }
    public ArrayList<Loan> getActiveLoans() {
        ArrayList<Loan> activeLoans = new ArrayList<>();
        for (Loan loan : loans) {
            //if false not returned, so with ! -> not returned = true
            if (!loan.getReturned()) {
                activeLoans.add(loan);
            }
        }
        return activeLoans;
    }
    public ArrayList<Reservation> getReservations() {
        return reservations;
    }
    public ArrayList<Member> getMembers() {
        return members;
    }
    public ArrayList<LibraryItem> getItems() {
        return items;
    }
    public int getOverdueCount() {
        int overdueCount = 0;
        for (Loan loan : loans) {
            if (loan.isOverdue()) {
                overdueCount++;
            }
        }
        return overdueCount;
    }

    //this method allows is the base for a search bar. for ex. 'java' and all the title names with 'java' are returned
    //.contains() checks any of the characters in that specific order. gram -> java programming
    public ArrayList<LibraryItem> searchItems (String keyword) { //can return multiple items
        //validation
        if (keyword == null || keyword.isBlank()) {
            return new ArrayList<>(); //this basically returns an empty array list since there are no titles blank
        }
        ArrayList<LibraryItem> results = new ArrayList<>();
        for (LibraryItem item : items) {
            if(item.getItemName().toLowerCase().contains(keyword.toLowerCase().strip())) {
                results.add(item);
            }
        }
        return results;
    }


    //THESE METHODS HELP US FIND A MEMBER, LIBRARYITEM OR LOAN BY ITS ID
    public Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }
    public LibraryItem findItemById(String itemId) {
        for (LibraryItem item : items) {
            if (item.getItemId().equals(itemId)) {
                return item;
            }
        }
        return null;
    }
    public Loan findLoanById(String loanId) {
        for (Loan loan : loans) {
            if (loan.getLoanId().equals(loanId)) {
                return loan;
            }
        }
        return null;
    }

    //                          (PART 3) Seed data for the arrayslists

    public void initializeSeedData() {
        //                              ITEMS
        //      BOOKS
        items.add(new Book("B001", "Because You Are Allah", "Ali Jabr AlFifi", 7));
        items.add(new Book("B002", "The Benefits", "Ibn AlQayyim AlJawziyyah", 5));
        items.add(new Book("B003", "The History of The New Spain", "Bernal Díaz del Castillo", 4));
        items.add(new Book("B004", "Total History of The Second World War", "Olivier Wieviorka", 6));
        items.add(new Book("B005", "Introduction to Algorithms", "Thomas H. Cormen, Charles E. Leiserson, Ronald L. Rivest, and Clifford Stein", 12));
        //      EBOOKS
        items.add(new EBook("E001","The Sealed Nectar", "Safiur Rahman Mubarakpuri", 10));
        items.add(new EBook("E002","Inner Dimensions of The Prayer", "Ibn AlQayyim AlJawziyyah", 10));
        items.add(new EBook("E003", "Don Quijote of the Mancha", "Miguel Cervantes", 2));
        items.add(new EBook("E004","Crime and Punishment", "Fyodór Dostoevsky", 6));
        items.add(new EBook("E005","The Arrogance Of Biology", "Sheila Jasanoff", 4));
        items.add(new EBook("E006", "Head First C", "David Griffiths & Dawn Griffiths", 3));
        //                              MEMBERS
        //      STUDENTS
        members.add(new StudentMember("S001", "Nada AlAshaar"));
        members.add(new StudentMember("S002", "Robert McLaughing"));
        members.add(new StudentMember("S003", "Fatima AlBalushi"));
        members.add(new StudentMember("S004", "Mohammed AlFifi"));
        members.add(new StudentMember("S005", "AbdulRahman AlSaadi"));
        members.add(new StudentMember("S006", "Madiha Syeda"));
        //      STAFF
        members.add(new StaffMember("ST001", "Lupe Afonso"));
        members.add(new StaffMember("ST002", "David Griffiths"));
        members.add(new StaffMember("ST004", "Ahmed AlBalushi"));
        members.add(new StaffMember("ST005", "Sofia García"));

        //                              LOANS
        // this is to have seed overdue loans and show their behaviour
        loans.add(new Loan("L001", findMemberById("S006"),findItemById("B002"), false, LocalDate.now().minusDays(2)));
        loans.add(new Loan("L002", findMemberById("ST005"),findItemById("B005"), false, LocalDate.now().minusDays(6)));

    }

}
