package transactions;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FineCalculator {

    private static final double DAILY_FINE = 0.100;

    public long calculateOverdueDays(LocalDate dueDate,
                                     LocalDate returnDate) {

        long days = ChronoUnit.DAYS.between(
                dueDate, returnDate);

        return Math.max(0, days);
    }

    public double calculateFine(LocalDate dueDate,
                                LocalDate returnDate) {

        long overdueDays = calculateOverdueDays(
                dueDate, returnDate);

        return overdueDays * DAILY_FINE;
    }
}
