import model.*;
import service.*;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DataInitializer {

    public static void initialize() {

        File database = new File("database.txt");

        if (database.exists() && database.length() > 0) {
            System.out.println("Database already contains data.");
            return;
        }

        System.out.println("Initializing default database...");

        UserRepository userRepository = new UserRepository();
        BookRepository bookRepository = new BookRepository();
        BorrowingRepository borrowingRepository =
                new BorrowingRepository();

        Librarian admin = new Librarian(
                1,
                "Admin",
                "Administrator",
                30,
                "901234567",
                PasswordUtil.hashPassword("admin123")
        );

        Student student1 = new Student(
                2,
                "Anvar",
                "Salimov",
                20,
                "501234567",
                PasswordUtil.hashPassword("user123")
        );

        Student student2 = new Student(
                3,
                "Ali",
                "Valiyev",
                21,
                "551234567",
                PasswordUtil.hashPassword("user123")
        );

        userRepository.saveUser(admin);
        userRepository.saveUser(student1);
        userRepository.saveUser(student2);

        List<Book> books = new ArrayList<>();

        books.add(new Book(
                1, "Clean Code",
                "Robert C. Martin",
                "Programming", true
        ));

        books.add(new Book(
                2, "Effective Java",
                "Joshua Bloch",
                "Java", true
        ));

        books.add(new Book(
                3, "Head First Java",
                "Kathy Sierra and Bert Bates",
                "Java", true
        ));

        books.add(new Book(
                4, "Python Crash Course",
                "Eric Matthes",
                "Python", true
        ));

        books.add(new Book(
                5, "The Pragmatic Programmer",
                "David Thomas and Andrew Hunt",
                "Software Engineering", true
        ));

        LocalDate today = LocalDate.now();

        List<BookBorrowing> borrowings = new ArrayList<>();

        borrowings.add(new BookBorrowing(
                1,
                2,
                1,
                today.minusDays(3),
                today.plusDays(11),
                null
        ));

        borrowings.add(new BookBorrowing(
                2,
                2,
                2,
                today.minusDays(2),
                today.plusDays(12),
                null
        ));

        borrowings.add(new BookBorrowing(
                3,
                3,
                3,
                today.minusDays(1),
                today.plusDays(13),
                null
        ));

        for (BookBorrowing borrowing : borrowings) {

            for (Book book : books) {

                if (book.getId() == borrowing.getBookId()) {
                    book.setAvailable(false);
                }
            }
        }

        bookRepository.saveAll(books);
        borrowingRepository.saveAll(borrowings);

        System.out.println("Default database created successfully!");
        System.out.println("1 Admin created.");
        System.out.println("2 Students created.");
        System.out.println("5 Books created.");
        System.out.println("3 Borrowing records created.");
    }
}