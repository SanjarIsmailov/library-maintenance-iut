package model;

public class Librarian extends User {

    public Librarian(int id, String name, String surname,
                     int age, String phoneNumber, String passwordHash) {

        super(id, name, surname, age, phoneNumber, passwordHash);
    }

    @Override
    public void displayInfo() {

        System.out.println("\n===== LIBRARIAN INFORMATION =====");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Surname: " + getSurname());
        System.out.println("Age: " + getAge());
        System.out.println("Phone: " + getPhoneNumber());
        System.out.println("Role: Librarian");
    }
}
