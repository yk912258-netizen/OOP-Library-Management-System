package org.example;


import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static Library library = new Library();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== Library Lending System =====");
            System.out.println("1. Add Item");
            System.out.println("2. Add Member");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. List Catalog");
            System.out.println("6. Report");
            System.out.println("7. Exit");
            System.out.println("8. Search Item by Title");
            System.out.println("9. Show Available Items Only");

            System.out.print("Enter choice: ");

            try {

                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        addItem();
                        break;

                    case 2:
                        addMember();
                        break;

                    case 3:
                        borrowItem();
                        break;

                    case 4:
                        returnItem();
                        break;

                    case 5:
                        library.listCatalog();
                        break;

                    case 6:
                        library.printReport();
                        break;

                    case 7:
                        System.out.println("Goodbye!");
                        break;

                    case 8:
                        System.out.print("Enter title to search: ");
                        String title = scanner.nextLine();
                        library.searchByTitle(title);
                        break;

                    case 9:
                        library.listAvailableItems();
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");
                choice = 0;

            } catch (LibraryException e) {

                System.out.println("Error: " + e.getMessage());
                choice = 0;

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());
                choice = 0;
            }

        } while (choice != 7);

        scanner.close();
    }

    private static void addItem() {

        System.out.println("\nChoose Item Type:");
        System.out.println("1. Book");
        System.out.println("2. Magazine");
        System.out.println("3. DVD");

        int type = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter title: ");
        String title = scanner.nextLine();

        LibraryItem item;

        switch (type) {

            case 1:

                System.out.print("Enter author: ");
                String author = scanner.nextLine();

                System.out.print("Enter pages: ");
                int pages = Integer.parseInt(scanner.nextLine());

                item = new Book(title, author, pages);
                break;

            case 2:

                System.out.print("Enter issue number: ");
                int issueNumber = Integer.parseInt(scanner.nextLine());

                item = new Magazine(title, issueNumber);
                break;

            case 3:

                System.out.print("Enter runtime minutes: ");
                int runtime = Integer.parseInt(scanner.nextLine());

                item = new DVD(title, runtime);
                break;

            default:

                System.out.println("Invalid item type.");
                return;
        }

        library.addItem(item);

        System.out.println("Item added successfully. ID: " + item.getId());
    }

    private static void addMember() {

        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter member name: ");
        String name = scanner.nextLine();

        System.out.print("Enter maximum allowed items: ");
        int maxAllowed = Integer.parseInt(scanner.nextLine());

        Member member = new Member(memberId, name, maxAllowed);

        library.addMember(member);

        System.out.println("Member added successfully.");
    }

    private static void borrowItem() throws LibraryException {

        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();

        library.borrowItem(memberId, itemId);
    }

    private static void returnItem() throws LibraryException {

        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine();

        System.out.print("Enter item ID: ");
        String itemId = scanner.nextLine();

        library.returnItem(memberId, itemId);
    }
}
