package transactions;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.UUID;

public class LoanManager {

    private final List<Loan> loans;
    private final FineCalculator fineCalculator;

    public LoanManager() {
        loans = new ArrayList<>();
        fineCalculator = new FineCalculator();
    }

    public List<Loan> getAllLoans() {
        return new ArrayList<>(loans);
    }

    public Loan findLoanById(String loanId) {

        for (Loan loan : loans) {
            if (loan.getLoanId().equals(loanId)) {
                return loan;
            }
        }

        return null;
    }

    public Loan borrowItem(String memberId,
                           String itemId,
                           boolean itemAvailable,
                           int borrowingLimit,
                           int loanPeriod) {

        if (memberId == null || memberId.isBlank()
                || itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException(
                    "Member ID and Item ID are required.");
        }

        if (borrowingLimit <= 0 || loanPeriod <= 0) {
            throw new IllegalArgumentException(
                    "Invalid borrowing policy.");
        }

        if (!itemAvailable) {
            throw new IllegalStateException(
                    "Item is not available.");
        }

        int activeLoans = 0;

        for (Loan loan : loans) {

            if (loan.getStatus() != LoanStatus.RETURNED) {

                if (loan.getItemId().equals(itemId)) {
                    throw new IllegalStateException(
                            "Item is already borrowed.");
                }

                if (loan.getMemberId().equals(memberId)) {
                    activeLoans++;
                }
            }
        }

        if (activeLoans >= borrowingLimit) {
            throw new IllegalStateException(
                    "Borrowing limit exceeded.");
        }

        String loanId = UUID.randomUUID().toString();

        LocalDate borrowDate = LocalDate.now();

        LocalDate dueDate =
                borrowDate.plusDays(loanPeriod);

        Loan loan = new Loan(
                loanId,
                memberId,
                itemId,
                borrowDate,
                dueDate
        );

        loans.add(loan);

        return loan;
    }

    public double returnItem(String loanId) {

        Loan loan = findLoanById(loanId);

        if (loan == null) {
            throw new IllegalArgumentException(
                    "Loan not found.");
        }

        LocalDate returnDate = LocalDate.now();

        loan.markAsReturned(returnDate);

        return fineCalculator.calculateFine(
                loan.getDueDate(),
                returnDate
        );
    }

    public void renewItem(String loanId,
                          int extraDays,
                          int maxRenewals,
                          boolean hasReservation) {

        Loan loan = findLoanById(loanId);

        if (loan == null) {
            throw new IllegalArgumentException(
                    "Loan not found.");
        }

        if (loan.getRenewalCount() >= maxRenewals) {
            throw new IllegalStateException(
                    "Renewal limit exceeded.");
        }

        if (hasReservation) {
            throw new IllegalStateException(
                    "Item is reserved by another member.");
        }

        loan.renew(extraDays);
    }

    public void updateLoanStatuses() {

        for (Loan loan : loans) {
            loan.updateStatus();
        }
    }

    public List<Loan> getActiveLoans() {

        updateLoanStatuses();

        List<Loan> activeLoans = new ArrayList<>();

        for (Loan loan : loans) {

            if (loan.getStatus() == LoanStatus.ACTIVE) {
                activeLoans.add(loan);
            }
        }

        return activeLoans;
    }

    public List<Loan> getOverdueLoans() {

        updateLoanStatuses();

        List<Loan> overdueLoans = new ArrayList<>();

        for (Loan loan : loans) {

            if (loan.getStatus() == LoanStatus.OVERDUE) {
                overdueLoans.add(loan);
            }
        }

        return overdueLoans;
    }
}