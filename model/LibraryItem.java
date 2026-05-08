package model;

import java.time.LocalDate;

public abstract class LibraryItem {
    protected String itemId;
    protected String title;
    protected String author;
    protected LocalDate publishDate;
    protected boolean isAvailable;
    protected String borrowedBy;
    protected LocalDate borrowDate;

    public LibraryItem(String itemId, String title, String author, LocalDate publishDate) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
        this.publishDate = publishDate;
        this.isAvailable = true;
        this.borrowedBy = null;
        this.borrowDate = null;
    }

    public abstract double calculateLateFee(LocalDate returnDate);

    public String getItemId() {
        return itemId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDate getPublishDate() {
        return publishDate;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getBorrowedBy() {
        return borrowedBy;
    }

    public void setBorrowedBy(String borrowedBy) {
        this.borrowedBy = borrowedBy;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public abstract String getItemType();

    @Override
    public String toString() {
        return getItemType() + " - " + title + " by " + author;
    }
}
