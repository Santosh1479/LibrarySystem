package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Book extends LibraryItem {
    private final String isbn;
    private final int pages;
    private static final int LOAN_PERIOD_DAYS = 14;
    private static final double LATE_FEE_PER_DAY = 1.0;

    public Book(String itemId, String title, String author, LocalDate publishDate, String isbn, int pages) {
        super(itemId, title, author, publishDate);
        this.isbn = isbn;
        this.pages = pages;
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
        return "Book";
    }

    public String getIsbn() {
        return isbn;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public String toString() {
        return super.toString() + " (ISBN: " + isbn + ", Pages: " + pages + ")";
    }
}
