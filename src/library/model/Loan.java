package library.model;

import java.time.LocalDate; //for getting the date and using .plusDays and .isAfter()
                            //of manually creating the methods for now
import java.time.temporal.ChronoUnit; // to calculate days overdue. returns long instead of int or double.

public class Loan {
    private String loanId;
    private Member member; //loan stores the reference to a member and a libraryItem. In UML later this is called Association
    private LibraryItem item; //this LibraryItem object can have Book or EBook
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private boolean returned;

    //                OVERLOADED CONSTRUCTORS
    //first constructor
    public Loan (String loanId, Member member, LibraryItem item, boolean returned) {
        if (loanId == null||loanId.isBlank()) {
            throw new IllegalArgumentException("Loan ID cannot be empty");
        }
        //loan and member don't need .isBlank() because they're objects not strings. either object or null
        this.loanId = loanId;
        if (member==null) {
            throw new IllegalArgumentException("Member cannot be null");
        }
        this.member = member;
        if (item==null) {
            throw new IllegalArgumentException("Library item cannot be null");
        }
        this.item = item;
        this.borrowDate = LocalDate.now();
        this.dueDate = (borrowDate.plusDays(member.getLoanDuration())); //object collaboration
        this.returned = returned;
    }
    //second constructor to add members with an overdue loan in the seed data
    public Loan (String loanId, Member member, LibraryItem item, boolean returned, LocalDate dueDate) {
        if (loanId == null||loanId.isBlank()) {
            throw new IllegalArgumentException("Loan ID cannot be empty");
        }
        //loan and member don't need .isBlank() because they're objects not strings. either object or null
        this.loanId = loanId;
        if (member==null) {
            throw new IllegalArgumentException("Member cannot be null");
        }
        this.member = member;
        if (item==null) {
            throw new IllegalArgumentException("Library item cannot be null");
        }
        this.item = item;
        if (dueDate == null) {
            throw new IllegalArgumentException("Due date cannot be null");
        }
        this.dueDate = dueDate;
        this.borrowDate = dueDate.minusDays(member.getLoanDuration());
        this.returned = returned;
    }


    public void setDueDate(LocalDate dueDate) {//good for renewal
        this.dueDate = dueDate;
    }
    public void setReturned(boolean returned) {//when student returns it
        this.returned = returned;
    }

    public String getLoanId() {
        return loanId;
    }
    public Member getMember() {
        return member;
    }
    public LibraryItem getItem() {
        return item;
    }
    public LocalDate getBorrowDate() {
        return borrowDate;
    }
    public LocalDate getDueDate() {
        return dueDate;
    }
    public boolean getReturned() {
        return returned;
    }

    public boolean isOverdue() {
        return !returned && LocalDate.now().isAfter(dueDate);
        //will be positive if its overdue
    }
    public int calculateDaysLate() { //calculates the days overdue for Members canculateFine()
        if (!isOverdue()) {
            return 0; //if not overdue, days late is 0
        }
        return (int) ChronoUnit.DAYS.between(dueDate, LocalDate.now());
        //calculates days late and transform it to int
    }

}
