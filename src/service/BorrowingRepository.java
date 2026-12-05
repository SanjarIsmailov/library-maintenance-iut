
package service;

import model.BookBorrowing;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BorrowingRepository {

    private static final String FILE_NAME = "borrowings.txt";

    public void saveBorrowing(BookBorrowing borrowing) {

        List<BookBorrowing> borrowings = getAllBorrowings();

        borrowings.add(borrowing);

        saveAll(borrowings);
    }

    public void saveAll(List<BookBorrowing> borrowings) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME))) {

            for (BookBorrowing borrowing : borrowings) {

                writer.write(
                        borrowing.getId() + "|" +
                                borrowing.getStudentId() + "|" +
                                borrowing.getBookId() + "|" +
                                borrowing.getBorrowDate() + "|" +
                                borrowing.getDueDate() + "|" +
                                (borrowing.getReturnDate() == null
                                        ? "null"
                                        : borrowing.getReturnDate())
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving borrowings: " + e.getMessage());
        }
    }

    public List<BookBorrowing> getAllBorrowings() {

        List<BookBorrowing> borrowings = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return borrowings;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 6) {
                    continue;
                }

                LocalDate returnDate = data[5].equals("null")
                        ? null
                        : LocalDate.parse(data[5]);

                borrowings.add(new BookBorrowing(
                        Integer.parseInt(data[0]),
                        Integer.parseInt(data[1]),
                        Integer.parseInt(data[2]),
                        LocalDate.parse(data[3]),
                        LocalDate.parse(data[4]),
                        returnDate
                ));
            }

        } catch (IOException | RuntimeException e) {
            System.out.println("Error reading borrowings: " + e.getMessage());
        }

        return borrowings;
    }

    public int generateId() {

        int maxId = 0;

        for (BookBorrowing borrowing : getAllBorrowings()) {
            maxId = Math.max(maxId, borrowing.getId());
        }

        return maxId + 1;
    }
}
