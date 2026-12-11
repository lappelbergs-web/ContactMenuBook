package se.ecutbildning.leo;

import java.io.IOException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import se.ecutbildning.leo.models.Contact;
import se.ecutbildning.leo.models.ContactBook;

public class Menu {
    private static final String FILE_NAME = "contacts.json";
    private static final int NO_CONTACT = -1;

    private static final String NOT_A_NUMBER = "Please enter a valid number.";
    private static final String NO_CONTACTS = "No contacts yet.";
    private static final String LOAD_FAILED = "Could not load contacts: ";
    private static final String SAVE_FAILED = "Could not save contacts: ";
    private static final String CHANGE_NOT_SAVED = "Your change was not saved.";

    private final Scanner scanner = new Scanner(System.in);
    private final ContactBook contactBook = new ContactBook();

    void run() {
        loadContacts();
        try {
            menuLoop();
        } catch (NoSuchElementException e) {
            IO.println();
            IO.println("Input ended.");
        }
        IO.println("Goodbye!");
    }

    void menuLoop() {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readChoice();
            switch (choice) {
                case 1 -> addContact();
                case 2 -> listContacts();
                case 3 -> showContact();
                case 4 -> editContact();
                case 5 -> deleteContact();
                case 0 -> running = false;
                default -> IO.println("Unknown choice: " + choice);
            }
        }
    }

    void showMenu() {
        IO.println("\n=== Contact book ===");
        IO.println("1. Add contact");
        IO.println("2. Show all contacts");
        IO.println("3. Show one contact");
        IO.println("4. Edit contact");
        IO.println("5. Delete contact");
        IO.println("0. Quit");
        IO.print("Choose: ");
    }

    void addContact() {
        String name = readName("Name: ");
        String email = readEmail("Email: ");
        String phone = readPhone("Phone: ");
        try {
            contactBook.addContact(new Contact(name, email, phone));
        } catch (IllegalArgumentException e) {
            IO.println("Error: " + e.getMessage());
            return;
        }
        IO.println("Contact added.");
        saveContacts();
    }

    void listContacts() {
        if (contactBook.size() == 0) {
            IO.println(NO_CONTACTS);
            return;
        }
        for (int i = 0; i < contactBook.size(); i++) {
            IO.println((i + 1) + ". " + contactBook.getContact(i));
        }
    }

    void showContact() {
        int index = chooseContact();
        if (index == NO_CONTACT) {
            return;
        }
        Contact contact = contactBook.getContact(index);
        IO.println("Name:  " + contact.getName());
        IO.println("Email: " + contact.getEmail());
        IO.println("Phone: " + contact.getPhone());
    }

    void editContact() {
        int index = chooseContact();
        if (index == NO_CONTACT) {
            return;
        }
        String name = readName("New name: ");
        String email = readEmail("New email: ");
        String phone = readPhone("New phone: ");
        try {
            contactBook.editContact(index, name, email, phone);
        } catch (IllegalArgumentException e) {
            IO.println("Error: " + e.getMessage());
            return;
        }
        IO.println("Contact updated.");
        saveContacts();
    }

    void deleteContact() {
        int index = chooseContact();
        if (index == NO_CONTACT) {
            return;
        }
        contactBook.removeContact(index);
        IO.println("Contact deleted.");
        saveContacts();
    }

    int chooseContact() {
        if (contactBook.size() == 0) {
            IO.println(NO_CONTACTS);
            return NO_CONTACT;
        }
        listContacts();
        IO.print("Contact number: ");
        Integer number = readNumber();
        while (number == null) {
            IO.print("Contact number: ");
            number = readNumber();
        }
        if (number < 1 || number > contactBook.size()) {
            IO.println("No contact with number " + number);
            return NO_CONTACT;
        }
        return number - 1;
    }

    int readChoice() {
        while (true) {
            Integer choice = readNumber();
            if (choice != null) {
                return choice;
            }
            IO.print("Choose: ");
        }
    }

    Integer readNumber() {
        String input = scanner.nextLine().trim();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            IO.println(NOT_A_NUMBER);
            return null;
        }
    }

    String readName(String prompt) {
        while (true) {
            IO.print(prompt);
            String name = scanner.nextLine();
            if (!name.isBlank()) {
                return name;
            }
            IO.println("Name cannot be empty.");
        }
    }

    String readEmail(String prompt) {
        while (true) {
            IO.print(prompt);
            String email = scanner.nextLine().trim();
            if (email.matches("\\S+@\\S+\\.\\S+")) {
                return email;
            }
            IO.println("Invalid email format (example: name@example.com).");
        }
    }

    String readPhone(String prompt) {
        while (true) {
            IO.print(prompt);
            String phone = scanner.nextLine().trim();
            if (phone.matches("\\+?\\d[\\d\\s-]{6,14}")) {
                return phone;
            }
            IO.println("Invalid phone number (7-15 characters: digits, spaces or hyphens, may start with +).");
        }
    }

    void loadContacts() {
        try {
            contactBook.loadFromFile(FILE_NAME);
        } catch (IOException | RuntimeException e) {
            IO.println(LOAD_FAILED + e.getMessage());
        }
    }

    void saveContacts() {
        try {
            contactBook.saveToFile(FILE_NAME);
        } catch (IOException e) {
            IO.println(SAVE_FAILED + e.getMessage() + ". " + CHANGE_NOT_SAVED);
        }
    }
}
