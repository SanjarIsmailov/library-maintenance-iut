package service;

import model.Book;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    private static final String FILE_NAME = "books.txt";

    public void saveBook(Book book) {

        List<Book> books = getAllBooks();

        books.add(book);

        saveAll(books);
    }

    public void saveAll(List<Book> books) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME))) {

            for (Book book : books) {

                writer.write(
                        book.getId() + "|" +
                                book.getTitle() + "|" +
                                book.getAuthor() + "|" +
                                book.getCategory() + "|" +
                                book.isAvailable()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    public List<Book> getAllBooks() {

        List<Book> books = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return books;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 5) {
                    continue;
                }

                try {

                    Book book = new Book(
                            Integer.parseInt(data[0]),
                            data[1],
                            data[2],
                            data[3],
                            Boolean.parseBoolean(data[4])
                    );

                    books.add(book);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid book record: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading books: " + e.getMessage());
        }

        return books;
    }

    public Book findById(int id) {

        for (Book book : getAllBooks()) {

            if (book.getId() == id) {
                return book;
            }
        }

        return null;
    }

    public List<Book> findByName(String name) {

        List<Book> results = new ArrayList<>();

        if (name == null || name.isBlank()) {
            return results;
        }

        for (Book book : getAllBooks()) {

            if (book.getTitle().toLowerCase()
                    .contains(name.trim().toLowerCase())) {

                results.add(book);
            }
        }

        return results;
    }

    public List<Book> findByAuthor(String author) {

        List<Book> results = new ArrayList<>();

        if (author == null || author.isBlank()) {
            return results;
        }

        for (Book book : getAllBooks()) {

            if (book.getAuthor().toLowerCase()
                    .contains(author.trim().toLowerCase())) {

                results.add(book);
            }
        }

        return results;
    }
}