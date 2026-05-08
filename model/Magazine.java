package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Magazine extends LibraryItem {
    private final String issueNumber;
    private final int issueMonth;
    private final int issueYear;
    private static final int LOAN_PERIOD_DAYS = 7;
    private static final double LATE_FEE_PER_DAY = 0.5;

    public Magazine(String itemId, String title, String author, LocalDate publishDate, 
                    String issueNumber, int issueMonth, int issueYear) {
        super(itemId, title, author, publishDate);
        this.issueNumber = issueNumber;
        this.issueMonth = issueMonth;
        this.issueYear = issueYear;
    }

    @Override
    public double calculateLateFee(LocalDate returnDate) {
        if (borrowDate == null) {
            return 0.0;
        }
        
        LocalDate dueDate = borrowDate.plusDays(LOAN_PERIOD_DAYS);
        if (returnDate.isAfter(dueDate)) {
            long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
            return daysLate * LATE_FEE_PER_DAY;
        }
        return 0.0;
    }

    @Override
    public String getItemType() {
        return "Magazine";
    }

    public String getIssueNumber() {
        return issueNumber;
    }

    public int getIssueMonth() {
        return issueMonth;
    }

    public int getIssueYear() {
        return issueYear;
    }

    @Override
    public String toString() {
        return super.toString() + " (Issue: " + issueNumber + ", " + issueMonth + "/" + issueYear + ")";
    }
}
