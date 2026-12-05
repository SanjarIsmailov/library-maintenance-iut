import model.*;
import service.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final AuthService authService = new AuthService();
    private static final UserRepository userRepository = new UserRepository();
    private static final BookRepository bookRepository = new BookRepository();
    private static final BorrowingRepository borrowingRepository =
            new BorrowingRepository();

    public static void main(String[] args) {

        DataInitializer.initialize();

        while (true) {

            System.out.println("\n================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    register();
                    break;

                case "2":
                    login();
                    break;

                case "0":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void register() {

        System.out.println("\n===== STUDENT REGISTRATION =====");

        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Surname: ");
        String surname = scanner.nextLine().trim();

        System.out.print("Age: ");
        int age;

        try {
            age = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Age must be a number!");
            return;
        }

        System.out.print("Phone number: ");
        String phone = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        authService.registerStudent(
                name, surname, age, phone, password
        );
    }

    private static void login() {

        System.out.println("\n===== LOGIN =====");

        System.out.print("Phone number: ");
        String phone = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = authService.login(phone, password);

        if (user == null) {
            return;
        }

        if (user instanceof Student) {
            studentMenu((Student) user);

        } else if (user instanceof Librarian) {
            librarianMenu((Librarian) user);
        }
    }

    private static void studentMenu(Student student) {

        while (true) {

            System.out.println("\n========== STUDENT MENU ==========");
            System.out.println("Welcome, " + student.getName());
            System.out.println("1. My Information");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. My Borrowing History");
            System.out.println("0. Logout");

            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    student.displayInfo();
                    break;

                case "2":
                    viewAllBooks();
                    break;

                case "3":
                    searchBook();
                    break;

                case "4":
                    borrowBook(student);
                    break;

                case "5":
                    returnBook(student);
                    break;

                case "6":
                    viewStudentHistory(student);
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void librarianMenu(Librarian librarian) {

        while (true) {

            System.out.println("\n========== LIBRARIAN MENU ==========");
            System.out.println("Welcome, " + librarian.getName());
            System.out.println("1. My Information");
            System.out.println("2. Add Book");
            System.out.println("3. Remove Book");
            System.out.println("4. Update Book");
            System.out.println("5. View All Books");
            System.out.println("6. View All Students");
            System.out.println("7. View All Borrowings");
            System.out.println("0. Logout");

            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    librarian.displayInfo();
                    break;

                case "2":
                    addBook();
                    break;

                case "3":
                    removeBook();
                    break;

                case "4":
                    updateBook();
                    break;

                case "5":
                    viewAllBooks();
                    break;

                case "6":
                    viewAllStudents();
                    break;

                case "7":
                    viewAllBorrowings();
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void viewAllBooks() {

        List<Book> books = bookRepository.getAllBooks();

        System.out.println("\n========== ALL BOOKS ==========");

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {
            book.displayInfo();
            System.out.println("-----------------------------");
        }
    }

    private static void searchBook() {

        System.out.println("\n========== SEARCH BOOK ==========");

        System.out.print("Enter book name: ");

        String name = scanner.nextLine().trim();

        List<Book> results = bookRepository.findByName(name);

        if (results.isEmpty()) {
            System.out.println("No books found!");
            return;
        }

        System.out.println("\nSearch Results:");

        for (Book book : results) {
            book.displayInfo();
            System.out.println("------------------------");
        }

        System.out.println("Found " + results.size() + " book(s).");
    }


    private static void addBook() {

        System.out.println("\n========== ADD BOOK ==========");

        System.out.print("Book title: ");
        String title = scanner.nextLine().trim();

        System.out.print("Author: ");
        String author = scanner.nextLine().trim();

        System.out.print("Category: ");
        String category = scanner.nextLine().trim();

        if (title.isEmpty() || author.isEmpty() || category.isEmpty()) {
            System.out.println("All fields are required!");
            return;
        }

        int id = 0;

        for (Book book : bookRepository.getAllBooks()) {
            id = Math.max(id, book.getId());
        }

        Book book = new Book(
                id + 1,
                title,
                author,
                category,
                true
        );

        bookRepository.saveBook(book);

        System.out.println("Book added successfully!");
    }

    private static void removeBook() {

        System.out.print("\nEnter book ID to remove: ");
        int id = readInt();

        if (id == -1) return;

        List<Book> books = bookRepository.getAllBooks();

        Book target = null;

        for (Book book : books) {
            if (book.getId() == id) {
                target = book;
                break;
            }
        }

        if (target == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!target.isAvailable()) {
            System.out.println("Cannot remove a borrowed book!");
            return;
        }

        books.remove(target);
        bookRepository.saveAll(books);

        System.out.println("Book removed successfully!");
    }

    private static void updateBook() {

        System.out.print("\nEnter book ID to update: ");
        int id = readInt();

        if (id == -1) return;

        List<Book> books = bookRepository.getAllBooks();

        Book target = null;

        for (Book book : books) {
            if (book.getId() == id) {
                target = book;
                break;
            }
        }

        if (target == null) {
            System.out.println("Book not found!");
            return;
        }

        System.out.print("New title: ");
        String title = scanner.nextLine().trim();

        System.out.print("New author: ");
        String author = scanner.nextLine().trim();

        System.out.print("New category: ");
        String category = scanner.nextLine().trim();

        if (title.isEmpty() || author.isEmpty() || category.isEmpty()) {
            System.out.println("All fields are required!");
            return;
        }

        target.setTitle(title);
        target.setAuthor(author);
        target.setCategory(category);

        bookRepository.saveAll(books);

        System.out.println("Book updated successfully!");
    }

    private static void borrowBook(Student student) {

        System.out.print("\nEnter book ID to borrow: ");
        int bookId = readInt();

        if (bookId == -1) return;

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("This book is already borrowed!");
            return;
        }

        LocalDate today = LocalDate.now();

        BookBorrowing borrowing = new BookBorrowing(
                borrowingRepository.generateId(),
                student.getId(),
                bookId,
                today,
                today.plusDays(14),
                null
        );

        borrowingRepository.saveBorrowing(borrowing);

        book.setAvailable(false);
        bookRepository.saveAll(bookRepository.getAllBooks());

        System.out.println("Book borrowed successfully!");
        System.out.println("Book: " + book.getTitle());
        System.out.println("Due date: " + today.plusDays(14));
    }

    private static void returnBook(Student student) {

        System.out.print("\nEnter book ID to return: ");
        int bookId = readInt();

        if (bookId == -1) return;

        List<BookBorrowing> borrowings =
                borrowingRepository.getAllBorrowings();

        BookBorrowing target = null;

        for (BookBorrowing borrowing : borrowings) {

            if (borrowing.getStudentId() == student.getId()
                    && borrowing.getBookId() == bookId
                    && !borrowing.isReturned()) {

                target = borrowing;
                break;
            }
        }

        if (target == null) {
            System.out.println("No active borrowing found!");
            return;
        }

        target.setReturnDate(LocalDate.now());

        borrowingRepository.saveAll(borrowings);

        Book book = findBook(bookId);

        if (book != null) {
            book.setAvailable(true);
            bookRepository.saveAll(bookRepository.getAllBooks());
        }

        System.out.println("Book returned successfully!");
    }

    private static void viewStudentHistory(Student student) {

        System.out.println("\n========== MY BORROWING HISTORY ==========");

        boolean found = false;

        for (BookBorrowing borrowing :
                borrowingRepository.getAllBorrowings()) {

            if (borrowing.getStudentId() == student.getId()) {

                borrowing.displayInfo();

                Book book = findBook(borrowing.getBookId());

                if (book != null) {
                    System.out.println("Book title: " + book.getTitle());
                }

                found = true;
            }
        }

        if (!found) {
            System.out.println("No borrowing history.");
        }
    }

    private static void viewAllBorrowings() {

        System.out.println("\n========== ALL BORROWINGS ==========");

        List<BookBorrowing> borrowings =
                borrowingRepository.getAllBorrowings();

        if (borrowings.isEmpty()) {
            System.out.println("No borrowing records.");
            return;
        }

        for (BookBorrowing borrowing : borrowings) {

            borrowing.displayInfo();

            User user = findUser(borrowing.getStudentId());
            Book book = findBook(borrowing.getBookId());

            System.out.println("Student: " +
                    (user == null ? "Unknown" : user.getName() + " " + user.getSurname()));

            System.out.println("Book: " +
                    (book == null ? "Unknown" : book.getTitle()));

            System.out.println("-----------------------------");
        }
    }

    private static void viewAllStudents() {

        System.out.println("\n========== ALL STUDENTS ==========");

        boolean found = false;

        for (User user : userRepository.getAllUsers()) {

            if (user instanceof Student) {
                user.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students registered.");
        }
    }

    private static Book findBook(int id) {

        for (Book book : bookRepository.getAllBooks()) {

            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    private static User findUser(int id) {

        for (User user : userRepository.getAllUsers()) {

            if (user.getId() == id) {
                return user;
            }
        }

        return null;
    }

    private static int readInt() {

        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number!");
            return -1;
        }
    }
}