package org.example;


import java.util.ArrayList;
import java.util.List;

public class Member {

    private String memberId;
    private String name;
    private int maxAllowed;

    private List<LibraryItem> borrowedItems;   //We used LibraryItem instead of Book because a member can borrow books
// ,magazines, and DVDs in the same list.


    // Constructor
    public Member(String memberId, String name, int maxAllowed) {

        if (memberId == null || memberId.trim().isEmpty()) {
            throw new IllegalArgumentException("Member ID cannot be empty");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        if (maxAllowed <= 0) {
            throw new IllegalArgumentException("Maximum allowed must be positive");
        }

        this.memberId = memberId;
        this.name = name;
        this.maxAllowed = maxAllowed;

        this.borrowedItems = new ArrayList<>();
    }

    // Getters
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getMaxAllowed() {
        return maxAllowed;
    }

    public List<LibraryItem> getBorrowedItems() {
        return new ArrayList<>(borrowedItems);
    }

    // Setters
    public void setName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.name = name;
    }

    public void setMaxAllowed(int maxAllowed) {

        if (maxAllowed <= 0 || maxAllowed < borrowedItems.size()) {
            throw new IllegalArgumentException("Invalid maximum allowed");
        }

        this.maxAllowed = maxAllowed;
    }

    // Borrowing Methods
    public int getBorrowedCount() {
        return borrowedItems.size();
    }

    public boolean canBorrowMore() {
        return borrowedItems.size() < maxAllowed;
    }

    public void addBorrowedItem(LibraryItem item) {
        borrowedItems.add(item);
    }

    public void removeBorrowedItem(LibraryItem item) {
        borrowedItems.remove(item);
    }
}

