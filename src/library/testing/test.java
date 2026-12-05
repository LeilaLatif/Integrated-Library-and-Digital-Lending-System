package library.testing;

//import library.model.Loan;
//import library.service.LibraryManager;

public class test {
   /* public static void main(String[] args) {
        LibraryManager library = new LibraryManager();
        library.initializeSeedData();

        System.out.println("========== TEST 1 ==========");
        System.out.println("Items loaded: " + library.getItems().size());
        System.out.println("Members loaded: " + library.getMembers().size());

        System.out.println("\n========== TEST 2 ==========");
        System.out.println(library.searchItems("Allah"));

        System.out.println("\n========== TEST 3 ==========");
        Loan loan1 = library.borrowItem("S001", "B001");
        System.out.println("Loan created: " + loan1.getLoanId());

        System.out.println("\n========== TEST 4 ==========");
        System.out.println("Active Loans: " + library.getActiveLoans().size());

        System.out.println("\n========== TEST 5 ==========");
        double fine = library.returnItem(loan1.getLoanId());
        System.out.println("Fine charged: " + fine);

        System.out.println("\n========== TEST 6 ==========");
        Loan loan2 = library.borrowItem("S002", "B002");
        library.renewLoan(loan2.getLoanId());
        System.out.println("Loan renewed successfully.");

        System.out.println("\n========== TEST 7 ==========");
        System.out.println("Overdue loans: " + library.getOverdueCount());

        System.out.println("\n========== TEST 8 ==========");
        try {
            library.borrowItem(
                    "S001",
                    "INVALID"
            );
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n========== TEST 9 ==========");
        try {
            library.borrowItem("INVALID", "B001");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\n========== TEST 10 ==========");
        System.out.println("History for S001:");
        System.out.println(library.getBorrowHistory("S001"));

        System.out.println(
                "\n========== ALL TESTS COMPLETED =========="
        );
    } */
}