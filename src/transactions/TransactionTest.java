package transactions;

public class TransactionTest {

    public static void main(String[] args) {

        LoanManager manager = new LoanManager();

        try {

            Loan loan = manager.borrowItem(
                    "M001", "B001", true, 3, 14
            );

            System.out.println("Borrowing successful!");
            System.out.println("Loan ID: " + loan.getLoanId());
            System.out.println("Due date: " + loan.getDueDate());

            manager.renewItem(
                    loan.getLoanId(), 7, 2, false
            );

            System.out.println("Renewal successful!");
            System.out.println("New due date: " + loan.getDueDate());

            System.out.println("Active loans: "
                    + manager.getActiveLoans().size());

            double fine = manager.returnItem(loan.getLoanId());

            System.out.println("Return successful!");
            System.out.println("Fine: " + fine + " OMR");
            System.out.println("Status: " + loan.getStatus());

            System.out.println("Active loans after return: "
                    + manager.getActiveLoans().size());

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}