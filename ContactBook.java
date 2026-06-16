import java.io.*;
import java.util.*;

class Contact {
    private String name;
    private String phoneNumber;
    private String email;
    
    public Contact(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
    
    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
    
    public void setName(String name) { this.name = name; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public void setEmail(String email) { this.email = email; }
    
    @Override
    public String toString() {
        return "Name: " + name + 
               "\nPhone: " + phoneNumber + 
               "\nEmail: " + email;
    }
}

public class ContactBook {
    private static ArrayList<Contact> contacts = new ArrayList<>();
    private static final String FILE_NAME = "contacts.txt";
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        loadContacts();
        
        System.out.println("📘 Welcome to Contact Book!");
        
        while (true) {
            System.out.println("\n--- Choose an Option ---");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            
            System.out.print("\nEnter your choice (1-5): ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    addContact(scanner);
                    break;
                case 2:
                    viewAllContacts();
                    break;
                case 3:
                    searchContact(scanner);
                    break;
                case 4:
                    deleteContact(scanner);
                    break;
                case 5:
                    saveContacts();
                    System.out.println("👋 Thank you for using Contact Book!");
                    scanner.close();
                    return;
                default:
                    System.out.println("❌ Invalid choice! Please enter 1-5.");
            }
        }
    }
    
    private static void addContact(Scanner scanner) {
        System.out.print("\nEnter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Phone Number: ");
        String phoneNumber = scanner.nextLine();
        
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        
        Contact contact = new Contact(name, phoneNumber, email);
        contacts.add(contact);
        
        saveContacts();
        System.out.println("✅ Contact added successfully!");
    }
    
    private static void viewAllContacts() {
        System.out.println("\n--- All Contacts ---");
        
        if (contacts.isEmpty()) {
            System.out.println("📭 No contacts found!");
            return;
        }
        
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println("\nContact #" + (i + 1));
            System.out.println(contacts.get(i));
        }
    }
    
    private static void searchContact(Scanner scanner) {
        System.out.print("\nEnter name to search: ");
        String searchName = scanner.nextLine();
        
        boolean found = false;
        for (Contact contact : contacts) {
            if (contact.getName().toLowerCase().contains(searchName.toLowerCase())) {
                System.out.println("\n✅ Found Contact:");
                System.out.println(contact);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("❌ Contact not found!");
        }
    }
    
    private static void deleteContact(Scanner scanner) {
        System.out.print("\nEnter name to delete: ");
        String deleteName = scanner.nextLine();
        
        boolean found = false;
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getName().toLowerCase().contains(deleteName.toLowerCase())) {
                System.out.println("\nDeleting contact:");
                System.out.println(contacts.get(i));
                contacts.remove(i);
                found = true;
                break;
            }
        }
        
        if (found) {
            saveContacts();
            System.out.println("✅ Contact deleted successfully!");
        } else {
            System.out.println("❌ Contact not found!");
        }
    }
    
    private static void saveContacts() {
        try {
            FileWriter writer = new FileWriter(FILE_NAME);
            for (Contact contact : contacts) {
                writer.write(contact.getName() + "|" + 
                           contact.getPhoneNumber() + "|" + 
                           contact.getEmail() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("❌ Error saving contacts: " + e.getMessage());
        }
    }
    
    private static void loadContacts() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) {
                return;
            }
            
            FileReader reader = new FileReader(file);
            BufferedReader buffer = new BufferedReader(reader);
            String line;
            
            while ((line = buffer.readLine()) != null) {
                String[] parts = line.split("|");
                if (parts.length == 3) {
                    Contact contact = new Contact(parts[0], parts[1], parts[2]);
                    contacts.add(contact);
                }
            }
            buffer.close();
            reader.close();
        } catch (IOException e) {
            System.out.println("❌ Error loading contacts: " + e.getMessage());
        }
    }
}