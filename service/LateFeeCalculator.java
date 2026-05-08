package service;

import model.LibraryItem;
import java.time.LocalDate;

public class LateFeeCalculator {

    public static double calculateFee(LibraryItem item, LocalDate returnDate) {
        if (item == null || returnDate == null) {
            return 0.0;
        }
        return item.calculateLateFee(returnDate);
    }

    public static double calculateTotalFees(java.util.Collection<LibraryItem> items, LocalDate returnDate) {
        double totalFees = 0.0;
        for (LibraryItem item : items) {
            totalFees += calculateFee(item, returnDate);
        }
        return totalFees;
    }

    public static double formatFee(double fee) {
        return Math.round(fee * 100.0) / 100.0;
    }

    public static String formatFeeAsString(double fee) {
        return String.format("$%.2f", formatFee(fee));
    }
}
