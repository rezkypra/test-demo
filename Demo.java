public class Demo {
    public static void main(String[] args) {
        ContactList contacts = new ContactList();

        contacts.add("John Doe", "081234567890");
        contacts.add("Jane Smith", "087654321098");
        contacts.add("Bob Wilson", "082345678901");

        contacts.list();

        System.out.println("\nTotal contacts: " + contacts.getCount());

        contacts.search("john");
        contacts.search("087");
        contacts.delete("Jane Smith");

        contacts.list();
    }
}
