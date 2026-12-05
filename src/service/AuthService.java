package service;

import model.*;

public class AuthService {

    private final UserRepository repository;

    public AuthService() {
        repository = new UserRepository();
    }

    public boolean registerStudent(
            String name,
            String surname,
            int age,
            String phone,
            String password) {

        if (name.isBlank() || surname.isBlank()
                || phone.isBlank() || password.isBlank()) {

            System.out.println("All fields are required!");
            return false;
        }

        if (age < 1 || age > 120) {
            System.out.println("Invalid age!");
            return false;
        }

        if (!phone.matches("\\+?[0-9]{9,15}")) {
            System.out.println("Invalid phone number!");
            return false;
        }

        if (password.length() < 6) {
            System.out.println("Password must contain at least 6 characters!");
            return false;
        }

        if (repository.phoneExists(phone)) {
            System.out.println("Phone number already registered!");
            return false;
        }

        String hashedPassword = PasswordUtil.hashPassword(password);

        Student student = new Student(
                repository.generateId(),
                name,
                surname,
                age,
                phone,
                hashedPassword
        );

        repository.saveUser(student);

        System.out.println("Registration successful!");

        return true;
    }

    public boolean registerLibrarian(
            String name,
            String surname,
            int age,
            String phone,
            String password) {

        if (name.isBlank() || surname.isBlank()
                || phone.isBlank() || password.length() < 6
                || age < 1 || age > 120
                || !phone.matches("\\+?[0-9]{9,15}")) {

            System.out.println("Invalid librarian information!");
            return false;
        }

        if (repository.phoneExists(phone)) {
            System.out.println("Phone number already registered!");
            return false;
        }

        String hashedPassword = PasswordUtil.hashPassword(password);

        Librarian librarian = new Librarian(
                repository.generateId(),
                name,
                surname,
                age,
                phone,
                hashedPassword
        );

        repository.saveUser(librarian);

        System.out.println("Librarian registered successfully!");

        return true;
    }

    public User login(String phone, String password) {

        User user = repository.findByPhone(phone);

        if (user == null) {
            System.out.println("User not found!");
            return null;
        }

        boolean correctPassword = PasswordUtil.verifyPassword(
                password,
                user.getPasswordHash()
        );

        if (!correctPassword) {
            System.out.println("Incorrect password!");
            return null;
        }

        System.out.println("Login successful!");

        return user;
    }
}
