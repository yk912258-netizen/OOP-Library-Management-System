package org.example;


import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Library {

    private Map<String, LibraryItem> catalog;
    private Map<String, Member> members;
    private Set<String> borrowedIds;

    public Library() {
        catalog = new HashMap<>();
        members = new HashMap<>();
        borrowedIds = new HashSet<>();
    }

    public void addItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }

        catalog.put(item.getId(), item);
    }

    public void addMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null");
        }

        members.put(member.getMemberId(), member);
    }

    public void borrowItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member not found.");
        }

        if (item == null) {
            throw new LibraryException("Item not found.");
        }

        if (item.isBorrowed()) {
            throw new LibraryException("Item " + itemId + " is already out.");
        }

        if (!member.canBorrowMore()) {
            throw new LibraryException("Member has reached the borrowing limit.");
        }

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);

        System.out.println("Borrowed " + itemId + " to " + memberId + ".");
    }

    public void returnItem(String memberId, String itemId)
            throws LibraryException {

        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("Member not found.");
        }

        if (item == null) {
            throw new LibraryException("Item not found.");
        }

        if (!member.getBorrowedItems().contains(item)) {
            throw new LibraryException("This member does not have this item.");
        }

        item.markReturned();
        member.removeBorrowedItem(item);
        borrowedIds.remove(itemId);

        System.out.println("Returned " + itemId + " successfully.");
    }

    public void listCatalog() {
        if (catalog.isEmpty()) {
            System.out.println("The catalog is empty.");
            return;
        }

        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    // BONUS 1: Search by Title
    public void searchByTitle(String title) {

        boolean found = false;

        for (LibraryItem item : catalog.values()) {

            if (item.getTitle().toLowerCase()
                    .contains(title.toLowerCase())) {

                item.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No items found with this title.");
        }
    }

    // BONUS 2: Show Available Items Only
    public void listAvailableItems() {

        boolean found = false;

        for (LibraryItem item : catalog.values()) {

            if (!item.isBorrowed()) {
                item.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available items.");
        }
    }

    // BONUS 3: Statistics by Type
    public void printReport() {

        Map<String, Integer> itemsByType = new HashMap<>();

        for (LibraryItem item : catalog.values()) {

            String type = item.getType();

            itemsByType.put(
                    type,
                    itemsByType.getOrDefault(type, 0) + 1
            );
        }

        System.out.println("\n---------- REPORT ----------");
        System.out.println("Total items     : " + catalog.size());
        System.out.println("Currently out   : " + borrowedIds.size());
        System.out.println("Borrowed ids    : " + borrowedIds);
        System.out.println("Items by type   : " + itemsByType);
        System.out.println("Total created   : " + LibraryItem.getTotalItemsCreated());
        System.out.println("----------------------------");
    }
}

