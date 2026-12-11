package se.ecutbildning.leo.models;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ContactBook {
    private static final String DUPLICATE_NAME = "A contact with this name already exists.";
    private static final String DUPLICATE_EMAIL = "A contact with this email already exists.";
    private static final Type CONTACT_LIST_TYPE = new TypeToken<ArrayList<Contact>>() {}.getType();

    private final ArrayList<Contact> contacts = new ArrayList<>();
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public void addContact(Contact contact) {
        checkDuplicate(contact.getName(), contact.getEmail(), null);
        contacts.add(contact);
    }

    public int size() {
        return contacts.size();
    }

    public Contact getContact(int index) {
        return contacts.get(index);
    }

    public void editContact(int index, String name, String email, String phone) {
        Contact contact = contacts.get(index);
        checkDuplicate(name, email, contact);
        contact.setName(name);
        contact.setEmail(email);
        contact.setPhone(phone);
    }

    public void removeContact(int index) {
        contacts.remove(index);
    }

    public void saveToFile(String filename) throws IOException {
        try (Writer writer = new FileWriter(filename)) {
            gson.toJson(contacts, writer);
        } catch (RuntimeException e) {
            throw new IOException(e);
        }
    }

    public void loadFromFile(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) {
            return;
        }
        List<Contact> loaded;
        try (Reader reader = new FileReader(file)) {
            loaded = gson.fromJson(reader, CONTACT_LIST_TYPE);
        } catch (RuntimeException e) {
            throw new IOException("The file is not valid contact data.", e);
        }
        if (loaded == null) {
            return;
        }
        ArrayList<Contact> cleaned = new ArrayList<>();
        for (Contact contact : loaded) {
            if (contact == null) {
                continue;
            }
            contact.setName(contact.getName());
            contact.setEmail(contact.getEmail());
            contact.setPhone(contact.getPhone());
            if (hasAllFields(contact)) {
                cleaned.add(contact);
            }
        }
        contacts.clear();
        contacts.addAll(cleaned);
    }

    private static boolean hasAllFields(Contact contact) {
        return isFilled(contact.getName())
                && isFilled(contact.getEmail())
                && isFilled(contact.getPhone());
    }

    private static boolean isFilled(String value) {
        return value != null && !value.isBlank();
    }

    private void checkDuplicate(String name, String email, Contact contactToSkip) {
        String newName = name.trim();
        String newEmail = email.trim();
        for (Contact existing : contacts) {
            if (existing == contactToSkip) {
                continue;
            }
            if (existing.getName().equalsIgnoreCase(newName)) {
                throw new IllegalArgumentException(DUPLICATE_NAME);
            }
            if (existing.getEmail().equalsIgnoreCase(newEmail)) {
                throw new IllegalArgumentException(DUPLICATE_EMAIL);
            }
        }
    }
}
