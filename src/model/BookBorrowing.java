
package model;

import java.time.LocalDate;

public class BookBorrowing {

    private int id;
    private int studentId;
    private int bookId;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public BookBorrowing(int id, int studentId, int bookId,
                         LocalDate borrowDate, LocalDate dueDate,
                         LocalDate returnDate) {

        this.id = id;
        this.studentId = studentId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = returnDate;
    }

    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getBookId() {
        return bookId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public void displayInfo() {

        System.out.println("\nBorrowing ID: " + id);
        System.out.println("Student ID: " + studentId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Borrow Date: " + borrowDate);
        System.out.println("Due Date: " + dueDate);

        System.out.println("Return Date: " +
                (returnDate == null ? "Not returned" : returnDate));
    }
}
