package transactions;

import java.time.LocalDate;

public class TransactionValidationTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        LoanManager manager = new LoanManager();

        System.out.println("=== TRANSACTION VALIDATION TESTS ===");

        // Test 1: Unavailable item
        expectError("Unavailable item", () ->
                manager.borrowItem("M001", "B001",
                        false, 3, 14));

        // Create a valid loan
        Loan loan = manager.borrowItem(
                "M001", "B001", true, 1, 14);

        // Test 2: Duplicate borrowing
        expectError("Already borrowed item", () ->
                manager.borrowItem("M002", "B001",
                        true, 3, 14));

        // Test 3: Borrowing limit
        expectError("Borrowing limit exceeded", () ->
                manager.borrowItem("M001", "B002",
                        true, 1, 14));

        // Test 4: Empty member ID
        expectError("Invalid member ID", () ->
                manager.borrowItem("", "B003",
                        true, 3, 14));

        // Test 5: Invalid loan ID
        expectError("Invalid loan ID", () ->
                manager.returnItem("INVALID"));

        // Test 6: Reserved item renewal
        expectError("Reserved item renewal", () ->
                manager.renewItem(
                        loan.getLoanId(), 7, 2, true));

        // Test 7: Invalid renewal period
        expectError("Invalid renewal period", () ->
                manager.renewItem(
                        loan.getLoanId(), -7, 2, false));

        // Test 8: Renewal limit
        manager.renewItem(
                loan.getLoanId(), 7, 1, false);

        expectError("Renewal limit exceeded", () ->
                manager.renewItem(
                        loan.getLoanId(), 7, 1, false));

        // Test 9: Duplicate return
        manager.returnItem(loan.getLoanId());

        expectError("Duplicate return", () ->
                manager.returnItem(loan.getLoanId()));

        // Test 10: Returned loan renewal
        expectError("Returned loan renewal", () ->
                manager.renewItem(
                        loan.getLoanId(), 7, 3, false));

        // Test 11: Overdue fine
        FineCalculator calculator = new FineCalculator();

        double fine = calculator.calculateFine(
                LocalDate.now().minusDays(5),
                LocalDate.now());

        check("Overdue fine calculation",
                Math.abs(fine - 0.500) < 0.0001);

        // Test 12: Overdue status
        Loan overdueLoan = new Loan(
                "L002", "M002", "B004",
                LocalDate.now().minusDays(19),
                LocalDate.now().minusDays(5));

        overdueLoan.updateStatus();

        check("Overdue status",
                overdueLoan.getStatus() == LoanStatus.OVERDUE);

        System.out.println("\n=== FINAL RESULTS ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }

    private static void expectError(
            String name, Runnable action) {

        try {
            action.run();
            check(name, false);

        } catch (IllegalArgumentException |
                 IllegalStateException e) {

            check(name, true);
            System.out.println("Reason: " + e.getMessage());
        }
    }

    private static void check(
            String name, boolean result) {

        if (result) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }
}