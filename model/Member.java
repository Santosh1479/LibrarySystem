package model;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private final String memberId;
    private final String name;
    private final String email;
    private final String phoneNumber;
    private final List<String> borrowedItemIds;
    private double outstandingFees;

    public Member(String memberId, String name, String email, String phoneNumber) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.borrowedItemIds = new ArrayList<>();
        this.outstandingFees = 0.0;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public List<String> getBorrowedItemIds() {
        return new ArrayList<>(borrowedItemIds);
    }

    public void addBorrowedItem(String itemId) {
        if (!borrowedItemIds.contains(itemId)) {
            borrowedItemIds.add(itemId);
        }
    }

    public void removeBorrowedItem(String itemId) {
        borrowedItemIds.remove(itemId);
    }

    public double getOutstandingFees() {
        return outstandingFees;
    }

    public void addOutstandingFees(double amount) {
        this.outstandingFees += amount;
    }

    public void payFees(double amount) {
        this.outstandingFees = Math.max(0, outstandingFees - amount);
    }

    public int getBorrowedItemCount() {
        return borrowedItemIds.size();
    }

    @Override
    public String toString() {
        return "Member{" +
                "memberId='" + memberId + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", itemsCount=" + borrowedItemIds.size() +
                ", outstandingFees=" + outstandingFees +
                '}';
    }
}
