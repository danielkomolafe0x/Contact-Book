import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class ContactBookApp {
    private static final String CONTACT_FILE = "contact.txt";
    private final Scanner scanner = new Scanner(System.in);
    private final ContactManager manager = new ContactManager(CONTACT_FILE);

    public static void main(String[] args) {
        ContactBookApp app = new ContactBookApp();
        System.out.println("   Welcome to Contact Book ");

        try {
            app.manager.loadContacts();
            System.out.println("[System] Contacts loaded successfully.");
        } catch (IOException e) {
            System.err.println("[Error] Could not load data: " + e.getMessage());
        }

        boolean exit = false;
        while (!exit) {
            app.showMenu();
            String choice = app.scanner.nextLine().trim();

            switch (choice) {
                case "1" -> app.addNewContact();
                case "2" -> app.displayAllContacts();
                case "3" -> app.searchForContact();
                case "4" -> app.persistData();
                case "5" -> {
                    app.persistData();
                    exit = true;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
        app.scanner.close();
    }

private void showMenu() {
    System.out.println("\n     MAIN MENU     ");
    System.out.println("1. Add Contact");
    System.out.println("2. View All Contacts");
    System.out.println("3. Search Contact");
    System.out.println("4. Save Data");
    System.out.println("5. Exit");
    System.out.print("Select an option: ");
}

private void addNewContact() {
    System.out.println("\n    ADD NEW CONTACT (Click on '#' to cancel)    ");
    System.out.print("Name: ");
    String name = scanner.nextLine().trim();
    if (name.equals("#")) return;

    System.out.print("Phone: ");
    String phone = scanner.nextLine().trim();
    if (phone.equals("#")) return;

    System.out.print("Email: ");
    String email = scanner.nextLine().trim();
    if (email.equals("#")) return;

    try {
        Contact newContact = new Contact(name, phone, email);
        manager.addContact(newContact);
        System.out.println("Contact added successfully!");
    } catch (IllegalArgumentException e) {
        System.out.println("Failed to add contact: " + e.getMessage());
    } catch (Exception e) {
        System.out.println("An unexpected error occurred: " + e.getMessage());
    }
}

private void displayAllContacts() {
    List<Contact> contacts = manager.getAllContacts();
    if (contacts.isEmpty()) {
        System.out.println("\nNo contacts found in your book.");
    } else {
        System.out.println("\n--- ALL CONTACTS (" + contacts.size() + ") ---");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i));
        }
    }
}

private void searchForContact() {
    System.out.print("\nEnter name to search for (type 'back' to return): ");
    String query = scanner.nextLine().trim();
    if (query.equalsIgnoreCase("back")) return;

    List<Contact> results = manager.searchByName(query);

    if (results.isEmpty()) {
        System.out.println("No contacts found matching '" + query + "'.");
    } else {
        System.out.println("\n--- SEARCH RESULTS ---");
        for (Contact contact : results) {
            System.out.println(contact);
        }
    }
}

    private void persistData() {
        try {
            manager.saveContacts();
            System.out.println("[System] Data saved to " + CONTACT_FILE);
        } catch (IOException e) {
            System.err.println("[Error] Failed to save data: " + e.getMessage());
        }
    }
}
