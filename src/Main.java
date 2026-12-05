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
            System.out.println("6. View All Users");
            System.out.println("7. Add User");
            System.out.println("8. Update User");
            System.out.println("9. Delete User");
            System.out.println("10. View All Borrowings");
            System.out.println("11. Add Borrowing");
            System.out.println("12. Update Borrowing");
            System.out.println("13. Delete Borrowing");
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
                    viewAllUsers();
                    break;

                case "7":
                    addUser();
                    break;

                case "8":
                    updateUser();
                    break;

                case "9":
                    deleteUser(librarian);
                    break;

                case "10":
                    viewAllBorrowings();
                    break;

                case "11":
                    addBorrowing();
                    break;

                case "12":
                    updateBorrowing();
                    break;

                case "13":
                    deleteBorrowing();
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

        while (true) {

            System.out.println("\n========== UPDATE BOOK ==========");
            System.out.println("1. Title (" + target.getTitle() + ")");
            System.out.println("2. Author (" + target.getAuthor() + ")");
            System.out.println("3. Category (" + target.getCategory() + ")");
            System.out.println("4. Availability (" + target.isAvailable() + ")");
            System.out.println("0. Done");
            System.out.print("Choose field to edit: ");

            String fieldChoice = scanner.nextLine().trim();

            switch (fieldChoice) {

                case "1":
                    System.out.print("New title: ");
                    String title = scanner.nextLine().trim();

                    if (title.isEmpty()) {
                        System.out.println("Title cannot be empty!");
                        break;
                    }

                    target.setTitle(title);
                    bookRepository.saveAll(books);
                    System.out.println("Title updated!");
                    break;

                case "2":
                    System.out.print("New author: ");
                    String author = scanner.nextLine().trim();

                    if (author.isEmpty()) {
                        System.out.println("Author cannot be empty!");
                        break;
                    }

                    target.setAuthor(author);
                    bookRepository.saveAll(books);
                    System.out.println("Author updated!");
                    break;

                case "3":
                    System.out.print("New category: ");
                    String category = scanner.nextLine().trim();

                    if (category.isEmpty()) {
                        System.out.println("Category cannot be empty!");
                        break;
                    }

                    target.setCategory(category);
                    bookRepository.saveAll(books);
                    System.out.println("Category updated!");
                    break;

                case "4":
                    System.out.print("Available? (true/false): ");
                    String availability = scanner.nextLine().trim();

                    if (!availability.equalsIgnoreCase("true")
                            && !availability.equalsIgnoreCase("false")) {
                        System.out.println("Invalid value!");
                        break;
                    }

                    target.setAvailable(Boolean.parseBoolean(availability));
                    bookRepository.saveAll(books);
                    System.out.println("Availability updated!");
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void viewAllUsers() {

        System.out.println("\n========== ALL USERS ==========");

        List<User> users = userRepository.getAllUsers();

        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        for (User user : users) {
            user.displayInfo();
            System.out.println("-----------------------------");
        }
    }

    private static void addUser() {

        System.out.println("\n========== ADD USER ==========");
        System.out.println("1. Student");
        System.out.println("2. Librarian");
        System.out.print("Choose role: ");

        String role = scanner.nextLine().trim();

        if (!role.equals("1") && !role.equals("2")) {
            System.out.println("Invalid role!");
            return;
        }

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

        if (role.equals("1")) {
            authService.registerStudent(name, surname, age, phone, password);
        } else {
            authService.registerLibrarian(name, surname, age, phone, password);
        }
    }

    private static void updateUser() {

        System.out.print("\nEnter user ID to update: ");
        int id = readInt();

        if (id == -1) return;

        List<User> users = userRepository.getAllUsers();

        User target = null;

        for (User user : users) {
            if (user.getId() == id) {
                target = user;
                break;
            }
        }

        if (target == null) {
            System.out.println("User not found!");
            return;
        }

        while (true) {

            System.out.println("\n========== UPDATE USER ==========");
            System.out.println("1. Name (" + target.getName() + ")");
            System.out.println("2. Surname (" + target.getSurname() + ")");
            System.out.println("3. Age (" + target.getAge() + ")");
            System.out.println("4. Phone (" + target.getPhoneNumber() + ")");
            System.out.println("0. Done");
            System.out.print("Choose field to edit: ");

            String fieldChoice = scanner.nextLine().trim();

            switch (fieldChoice) {

                case "1":
                    System.out.print("New name: ");
                    String name = scanner.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty!");
                        break;
                    }

                    target.setName(name);
                    userRepository.saveAll(users);
                    System.out.println("Name updated!");
                    break;

                case "2":
                    System.out.print("New surname: ");
                    String surname = scanner.nextLine().trim();

                    if (surname.isEmpty()) {
                        System.out.println("Surname cannot be empty!");
                        break;
                    }

                    target.setSurname(surname);
                    userRepository.saveAll(users);
                    System.out.println("Surname updated!");
                    break;

                case "3":
                    System.out.print("New age: ");
                    int age;

                    try {
                        age = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Age must be a number!");
                        break;
                    }

                    if (age < 1 || age > 120) {
                        System.out.println("Invalid age!");
                        break;
                    }

                    target.setAge(age);
                    userRepository.saveAll(users);
                    System.out.println("Age updated!");
                    break;

                case "4":
                    System.out.print("New phone number: ");
                    String phone = scanner.nextLine().trim();

                    if (!phone.matches("\\+?[0-9]{9,15}")) {
                        System.out.println("Invalid phone number!");
                        break;
                    }

                    boolean taken = false;

                    for (User user : users) {
                        if (user.getId() != target.getId()
                                && user.getPhoneNumber().equals(phone)) {
                            taken = true;
                            break;
                        }
                    }

                    if (taken) {
                        System.out.println("Phone number already in use!");
                        break;
                    }

                    target.setPhoneNumber(phone);
                    userRepository.saveAll(users);
                    System.out.println("Phone number updated!");
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void deleteUser(Librarian currentLibrarian) {

        System.out.print("\nEnter user ID to delete: ");
        int id = readInt();

        if (id == -1) return;

        if (id == currentLibrarian.getId()) {
            System.out.println("You cannot delete your own account!");
            return;
        }

        List<User> users = userRepository.getAllUsers();

        User target = null;

        for (User user : users) {
            if (user.getId() == id) {
                target = user;
                break;
            }
        }

        if (target == null) {
            System.out.println("User not found!");
            return;
        }

        for (BookBorrowing borrowing : borrowingRepository.getAllBorrowings()) {
            if (borrowing.getStudentId() == id && !borrowing.isReturned()) {
                System.out.println("Cannot delete user with active borrowings!");
                return;
            }
        }

        users.remove(target);
        userRepository.saveAll(users);

        System.out.println("User deleted successfully!");
    }

    private static void addBorrowing() {

        System.out.println("\n========== ADD BORROWING ==========");

        System.out.print("Enter student ID: ");
        int studentId = readInt();

        if (studentId == -1) return;

        User user = findUser(studentId);

        if (!(user instanceof Student)) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter book ID: ");
        int bookId = readInt();

        if (bookId == -1) return;

        List<Book> books = bookRepository.getAllBooks();

        Book book = null;

        for (Book b : books) {
            if (b.getId() == bookId) {
                book = b;
                break;
            }
        }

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
                studentId,
                bookId,
                today,
                today.plusDays(14),
                null
        );

        borrowingRepository.saveBorrowing(borrowing);

        book.setAvailable(false);
        bookRepository.saveAll(books);

        System.out.println("Borrowing created successfully!");
    }

    private static void updateBorrowing() {

        System.out.print("\nEnter borrowing ID to update: ");
        int id = readInt();

        if (id == -1) return;

        List<BookBorrowing> borrowings = borrowingRepository.getAllBorrowings();

        BookBorrowing target = null;

        for (BookBorrowing borrowing : borrowings) {
            if (borrowing.getId() == id) {
                target = borrowing;
                break;
            }
        }

        if (target == null) {
            System.out.println("Borrowing not found!");
            return;
        }

        while (true) {

            System.out.println("\n========== UPDATE BORROWING ==========");
            System.out.println("1. Due Date (" + target.getDueDate() + ")");
            System.out.println("2. Return Date (" +
                    (target.getReturnDate() == null ? "Not returned" : target.getReturnDate()) + ")");
            System.out.println("0. Done");
            System.out.print("Choose field to edit: ");

            String fieldChoice = scanner.nextLine().trim();

            switch (fieldChoice) {

                case "1":
                    System.out.print("New due date (YYYY-MM-DD): ");
                    String dueDateInput = scanner.nextLine().trim();

                    try {
                        LocalDate dueDate = LocalDate.parse(dueDateInput);
                        target.setDueDate(dueDate);
                        borrowingRepository.saveAll(borrowings);
                        System.out.println("Due date updated!");
                    } catch (Exception e) {
                        System.out.println("Invalid date format!");
                    }
                    break;

                case "2":
                    System.out.print("New return date (YYYY-MM-DD, or 'null'): ");
                    String returnDateInput = scanner.nextLine().trim();

                    if (returnDateInput.equalsIgnoreCase("null")) {
                        target.setReturnDate(null);
                        setBookAvailability(target.getBookId(), false);
                        borrowingRepository.saveAll(borrowings);
                        System.out.println("Return date cleared!");
                        break;
                    }

                    try {
                        LocalDate returnDate = LocalDate.parse(returnDateInput);
                        target.setReturnDate(returnDate);
                        borrowingRepository.saveAll(borrowings);
                        setBookAvailability(target.getBookId(), true);
                        System.out.println("Return date updated!");
                    } catch (Exception e) {
                        System.out.println("Invalid date format!");
                    }
                    break;

                case "0":
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void deleteBorrowing() {

        System.out.print("\nEnter borrowing ID to delete: ");
        int id = readInt();

        if (id == -1) return;

        List<BookBorrowing> borrowings = borrowingRepository.getAllBorrowings();

        BookBorrowing target = null;

        for (BookBorrowing borrowing : borrowings) {
            if (borrowing.getId() == id) {
                target = borrowing;
                break;
            }
        }

        if (target == null) {
            System.out.println("Borrowing not found!");
            return;
        }

        if (!target.isReturned()) {
            setBookAvailability(target.getBookId(), true);
        }

        borrowings.remove(target);
        borrowingRepository.saveAll(borrowings);

        System.out.println("Borrowing deleted successfully!");
    }

    private static void setBookAvailability(int bookId, boolean available) {

        List<Book> books = bookRepository.getAllBooks();

        for (Book book : books) {

            if (book.getId() == bookId) {
                book.setAvailable(available);
                bookRepository.saveAll(books);
                return;
            }
        }
    }

    private static void borrowBook(Student student) {

        System.out.print("\nEnter book ID to borrow: ");
        int bookId = readInt();

        if (bookId == -1) return;

        List<Book> books = bookRepository.getAllBooks();

        Book book = null;

        for (Book b : books) {
            if (b.getId() == bookId) {
                book = b;
                break;
            }
        }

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
        bookRepository.saveAll(books);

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

        setBookAvailability(bookId, true);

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
