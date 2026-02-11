public class Demo {
    public static void main(String[] args) {
        ContactList contacts = new ContactList();

        // tambah beberapa contact
        contacts.add("John Doe", "081234567890");
        contacts.add("Jane Smith", "087654321098");
        contacts.add("Bob Wilson", "082345678901");

        contacts.list();

        System.out.println("\nTotal contacts: " + contacts.getCount());

        // test delete
        contacts.delete("Jane Smith");

        contacts.list();
    }
}
