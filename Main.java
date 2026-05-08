import data.Database;
import java.time.LocalDate;
import java.util.Scanner;
import model.Book;
import model.Magazine;
import model.Member;
import service.LibraryManager;

public class Main {
    private static Database database;
    private static LibraryManager libraryManager;
    private static Scanner scanner;

    public static void main(String[] args) {
        database = new Database();
        libraryManager = new LibraryManager(database);
        scanner = new Scanner(System.in);

        initializeSampleData();

        boolean running = true;
        while (running) {
            displayMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addBook();
                    break;
                case "2":
                    addMagazine();
                    break;
                case "3":
                    addMember();
                    break;
                case "4":
                    borrowItem();
                    break;
                case "5":
                    returnItem();
                    break;
                case "6":
                    payFees();
                    break;
                case "7":
                    viewAvailableItems();
                    break;
                case "8":
                    viewMemberDetails();
                    break;
                case "9":
                    libraryManager.displayLibraryStatus();
                    break;
                case "0":
                    running = false;
                    System.out.println("Thank you for using the Library System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n=== Library Management System ===");
        System.out.println("1. Add a Book");
        System.out.println("2. Add a Magazine");
        System.out.println("3. Add a Member");
        System.out.println("4. Borrow an Item");
        System.out.println("5. Return an Item");
        System.out.println("6. Pay Fees");
        System.out.println("7. View Available Items");
        System.out.println("8. View Member Details");
        System.out.println("9. Display Library Status");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addBook() {
        System.out.print("Enter Item ID: ");
        String itemId = scanner.nextLine().trim();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Enter Number of Pages: ");
        int pages = Integer.parseInt(scanner.nextLine().trim());

        Book book = new Book(itemId, title, author, LocalDate.now(), isbn, pages);
        database.addItem(book);
        System.out.println("Book added successfully!");
    }

    private static void addMagazine() {
        System.out.print("Enter Item ID: ");
        String itemId = scanner.nextLine().trim();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter Publisher: ");
        String publisher = scanner.nextLine().trim();
        System.out.print("Enter Issue Number: ");
        String issueNumber = scanner.nextLine().trim();
        System.out.print("Enter Issue Month (1-12): ");
        int month = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Enter Issue Year: ");
        int year = Integer.parseInt(scanner.nextLine().trim());

        Magazine magazine = new Magazine(itemId, title, publisher, LocalDate.now(), issueNumber, month, year);
        database.addItem(magazine);
        System.out.println("Magazine added successfully!");
    }

    private static void addMember() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine().trim();

        Member member = new Member(memberId, name, email, phone);
        database.addMember(member);
        System.out.println("Member added successfully!");
    }

    private static void borrowItem() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Enter Item ID: ");
        String itemId = scanner.nextLine().trim();

        libraryManager.borrowItem(memberId, itemId);
    }

    private static void returnItem() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Enter Item ID: ");
        String itemId = scanner.nextLine().trim();

        libraryManager.returnItem(memberId, itemId);
    }

    private static void payFees() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Enter Payment Amount: ");
        double amount = Double.parseDouble(scanner.nextLine().trim());

        libraryManager.payFees(memberId, amount);
    }

    private static void viewAvailableItems() {
        System.out.println("\n=== Available Items ===");
        var availableItems = libraryManager.getAvailableItems();
        if (availableItems.isEmpty()) {
            System.out.println("No items available.");
        } else {
            for (var item : availableItems) {
                System.out.println(item);
            }
        }
    }

    private static void viewMemberDetails() {
        System.out.print("Enter Member ID: ");
        String memberId = scanner.nextLine().trim();
        Member member = database.getMember(memberId);

        if (member == null) {
            System.out.println("Member not found.");
        } else {
            System.out.println("\n" + member);
            System.out.println("Borrowed Items:");
            var borrowedItems = libraryManager.getMemberBorrowedItems(memberId);
            if (borrowedItems.isEmpty()) {
                System.out.println("  None");
            } else {
                for (var item : borrowedItems) {
                    System.out.println("  - " + item);
                }
            }
        }
    }

    private static void initializeSampleData() {
        // Add sample books
        database.addItem(new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald",
                LocalDate.of(1925, 4, 10), "978-0-7432-7356-5", 180));
        database.addItem(new Book("B002", "To Kill a Mockingbird", "Harper Lee",
                LocalDate.of(1960, 7, 11), "978-0-06-112008-4", 281));

        // Add sample magazines
        database.addItem(new Magazine("M001", "National Geographic", "Editor",
                LocalDate.of(2024, 3, 1), "251", 3, 2024));
        database.addItem(new Magazine("M002", "Time Magazine", "Editor",
                LocalDate.of(2024, 2, 1), "52", 2, 2024));

        // Add sample members
        database.addMember(new Member("MEM001", "John Doe", "john@example.com", "555-0101"));
        database.addMember(new Member("MEM002", "Jane Smith", "jane@example.com", "555-0102"));

        System.out.println("Sample data initialized.");
    }
}
