
package service;

import model.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private static final String FILE_NAME = "users.txt";

    public void saveUser(User user) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME, true))) {

            writer.write(
                    user.getId() + "|" +
                            user.getName() + "|" +
                            user.getSurname() + "|" +
                            user.getAge() + "|" +
                            user.getPhoneNumber() + "|" +
                            user.getPasswordHash() + "|" +
                            user.getClass().getSimpleName()
            );

            writer.newLine();

        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }

    public void saveAll(List<User> users) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(FILE_NAME))) {

            for (User user : users) {

                writer.write(
                        user.getId() + "|" +
                                user.getName() + "|" +
                                user.getSurname() + "|" +
                                user.getAge() + "|" +
                                user.getPhoneNumber() + "|" +
                                user.getPasswordHash() + "|" +
                                user.getClass().getSimpleName()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return users;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 7) {
                    continue;
                }

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String surname = data[2];
                int age = Integer.parseInt(data[3]);
                String phone = data[4];
                String passwordHash = data[5];
                String role = data[6];

                if (role.equals("Student")) {

                    users.add(new Student(
                            id, name, surname, age,
                            phone, passwordHash
                    ));

                } else if (role.equals("Librarian")) {

                    users.add(new Librarian(
                            id, name, surname, age,
                            phone, passwordHash
                    ));
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error reading users: " + e.getMessage());
        }

        return users;
    }

    public User findByPhone(String phone) {

        for (User user : getAllUsers()) {

            if (user.getPhoneNumber().equals(phone)) {
                return user;
            }
        }

        return null;
    }

    public User findById(int id) {

        for (User user : getAllUsers()) {

            if (user.getId() == id) {
                return user;
            }
        }

        return null;
    }

    public boolean phoneExists(String phone) {
        return findByPhone(phone) != null;
    }

    public int generateId() {

        int maxId = 0;

        for (User user : getAllUsers()) {
            maxId = Math.max(maxId, user.getId());
        }

        return maxId + 1;
    }
}
