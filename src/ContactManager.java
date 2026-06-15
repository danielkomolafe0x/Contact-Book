import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class ContactManager {
    private final List<Contact> contacts;
    private final String contactFile;

    public ContactManager(String contactFile) {
        this.contacts = new ArrayList<>();
        this.contactFile = contactFile;
    }

    public void addContact(Contact contact) {
        if (contact != null) {
            contacts.add(contact);
        }
    }

    public List<Contact> getAllContacts() {
        return new ArrayList<>(contacts);
    }

    public List<Contact> searchByName(String nameQuery) {
        List<Contact> results = new ArrayList<>();
        if (nameQuery == null || nameQuery.isBlank()) {
            return results;
        }

        String lowerQuery = nameQuery.toLowerCase();
        for (Contact contact : contacts) {
            if (contact.name().toLowerCase().contains(lowerQuery)) {
                results.add(contact);
            }
        }
        return results;
    }

    public void saveContacts() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(contactFile))) {
            for (Contact contact : contacts) {
                writer.write(contact.toFileString());
                writer.newLine();
            }
        }
    }

    public void loadContacts() throws IOException {
        File file = new File(contactFile);
        if (!file.exists()) {
            if (file.createNewFile()) {
                System.out.println("[System] New contact file created: " + contactFile);
            }
            return;
        }

        contacts.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;

                Contact contact = Contact.fromFileString(line);
                if (contact != null) {
                    contacts.add(contact);
                }
            }
        }
    }
}
