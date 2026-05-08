package service;

import data.Database;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import model.LibraryItem;
import model.Member;

public class LibraryManager {
    private final Database database;

    public LibraryManager(Database database) {
        this.database = database;
    }

    public boolean borrowItem(String memberId, String itemId) {
        Member member = database.getMember(memberId);
        LibraryItem item = database.getItem(itemId);

        if (member == null) {
            System.out.println("Error: Member not found.");
            return false;
        }

        if (item == null) {
            System.out.println("Error: Item not found.");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Error: Item is not available.");
            return false;
        }

        if (member.getOutstandingFees() > 0) {
            System.out.println("Error: Member has outstanding fees: $" + member.getOutstandingFees());
            return false;
        }

        item.setAvailable(false);
        item.setBorrowedBy(memberId);
        item.setBorrowDate(LocalDate.now());
        member.addBorrowedItem(itemId);

        System.out.println("Successfully borrowed: " + item.getTitle());
        return true;
    }

    public boolean returnItem(String memberId, String itemId) {
        Member member = database.getMember(memberId);
        LibraryItem item = database.getItem(itemId);

        if (member == null) {
            System.out.println("Error: Member not found.");
            return false;
        }

        if (item == null) {
            System.out.println("Error: Item not found.");
            return false;
        }

        if (item.isAvailable()) {
            System.out.println("Error: Item is already available.");
            return false;
        }

        if (!item.getBorrowedBy().equals(memberId)) {
            System.out.println("Error: This item was not borrowed by this member.");
            return false;
        }

        LocalDate returnDate = LocalDate.now();
        double lateFee = LateFeeCalculator.calculateFee(item, returnDate);

        item.setAvailable(true);
        item.setBorrowedBy(null);
        item.setBorrowDate(null);
        member.removeBorrowedItem(itemId);

        if (lateFee > 0) {
            member.addOutstandingFees(lateFee);
            System.out.println("Item returned. Late fee: " + LateFeeCalculator.formatFeeAsString(lateFee));
        } else {
            System.out.println("Item returned on time.");
        }

        return true;
    }

    public void payFees(String memberId, double amount) {
        Member member = database.getMember(memberId);

        if (member == null) {
            System.out.println("Error: Member not found.");
            return;
        }

        member.payFees(amount);

        System.out.println("Payment of " + LateFeeCalculator.formatFeeAsString(amount) + " processed.");
        System.out.println("Outstanding fees: " + LateFeeCalculator.formatFeeAsString(member.getOutstandingFees()));
    }

    public List<LibraryItem> getAvailableItems() {
        List<LibraryItem> availableItems = new ArrayList<>();
        for (LibraryItem item : database.getAllItems()) {
            if (item.isAvailable()) {
                availableItems.add(item);
            }
        }
        return availableItems;
    }

    public List<LibraryItem> getMemberBorrowedItems(String memberId) {
        Member member = database.getMember(memberId);
        List<LibraryItem> borrowedItems = new ArrayList<>();

        if (member != null) {
            for (String itemId : member.getBorrowedItemIds()) {
                LibraryItem item = database.getItem(itemId);
                if (item != null) {
                    borrowedItems.add(item);
                }
            }
        }

        return borrowedItems;
    }

    public void displayLibraryStatus() {
        System.out.println("\n=== Library Status ===");
        System.out.println("Total Items: " + database.getTotalItemsCount());
        System.out.println("Total Members: " + database.getTotalMembersCount());
        System.out.println("Available Items: " + getAvailableItems().size());
    }
}
