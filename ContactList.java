import java.util.ArrayList;

public class ContactList {
    private ArrayList<Contact> contacts;

    public ContactList() {
        contacts = new ArrayList<>();
    }

    public void add(String name, String phone) {
        Contact c = new Contact(name, phone);
        contacts.add(c);
        System.out.println("added: " + name);
    }

    public void list() {
        System.out.println("\n=== Contacts ===");
        for (int i = 0; i < contacts.size(); i++) {
            System.out.println((i + 1) + ". " + contacts.get(i));
        }
    }

    public void delete(String name) {
        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getName().equalsIgnoreCase(name)) {
                contacts.remove(i);
                System.out.println("deleted: " + name);
                return;
            }
        }
        System.out.println("not found");
    }

    public int getCount() {
        return contacts.size();
    }
}
