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

    public void search(String keyword) {
        System.out.println("\n=== Search Result ===");
        int found = 0;
        for (int i=0; i<contacts.size(); i++){
            String name = contacts.get(i).getName().toLowerCase();
            String phone = contacts.get(i).getPhone();
            if(name.contains(keyword.toLowerCase()) || phone.contains(keyword)){
                System.out.println((i+1) + ". " + contacts.get(i));
                found++;
            }
        }
        if(found == 0) System.out.println("not found");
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
