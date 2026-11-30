package transactions;

import java.time.LocalDate;

public class Loan {

    private final String loanId;
    private final String memberId;
    private final String itemId;
    private final LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private LoanStatus status;
    private int renewalCount;

    public Loan(String loanId, String memberId,
                String itemId, LocalDate borrowDate,
                LocalDate dueDate) {

        this.loanId = loanId;
        this.memberId = memberId;
        this.itemId = itemId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = null;
        this.status = LoanStatus.ACTIVE;
        this.renewalCount = 0;
    }

    public String getLoanId() {
        return loanId;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getItemId() {
        return itemId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public int getRenewalCount() {
        return renewalCount;
    }
    public void markAsReturned(LocalDate returnDate) {

        if (status == LoanStatus.RETURNED) {
            throw new IllegalStateException(
                    "Item has already been returned.");
        }

        if (returnDate == null ||
                returnDate.isBefore(borrowDate)) {
            throw new IllegalArgumentException(
                    "Invalid return date.");
        }

        this.returnDate = returnDate;
        this.status = LoanStatus.RETURNED;
    }
    public void renew(int extraDays) {

        if (status == LoanStatus.RETURNED) {
            throw new IllegalStateException(
                    "Returned loans cannot be renewed.");
        }

        if (LocalDate.now().isAfter(dueDate)) {
            throw new IllegalStateException(
                    "Overdue loans cannot be renewed.");
        }

        if (extraDays <= 0) {
            throw new IllegalArgumentException(
                    "Invalid renewal period.");
        }

        this.dueDate = dueDate.plusDays(extraDays);
        this.renewalCount++;
    }
    public void updateStatus() {

        if (status != LoanStatus.RETURNED) {

            if (LocalDate.now().isAfter(dueDate)) {
                status = LoanStatus.OVERDUE;
            } else {
                status = LoanStatus.ACTIVE;
            }
        }
    }
}