package model;

public class Student extends User {

    public Student(int id, String name, String surname,
                   int age, String phoneNumber, String passwordHash) {

        super(id, name, surname, age, phoneNumber, passwordHash);
    }

    @Override
    public void displayInfo() {

        System.out.println("\n===== STUDENT INFORMATION =====");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Surname: " + getSurname());
        System.out.println("Age: " + getAge());
        System.out.println("Phone: " + getPhoneNumber());
        System.out.println("Role: Student");
    }
}
