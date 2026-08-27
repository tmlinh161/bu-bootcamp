import java.util.*; 
 
public class ContactManager { 
 
    public static void main(String[] args) { 
 
        HashMap<String, Contact> contacts = new HashMap<>(); 
 
        // Step 4: add contacts here 
        contacts.put("lily",  new Contact("lily", "+1 777 777 7777")); 
        contacts.put("hailey",  new Contact("hailey",  "+1 888 888 8888")); 
        contacts.put("hanh", new Contact("hanh", "+1 999 999 9999"));
        contacts.put("julia", new Contact("julia", "+1 666 666 6666"));
        contacts.put("quynh", new Contact("quynh", "+1 555 555 5555"));
        contacts.put("ngoc", new Contact("ngoc","+1 444 444 4444"));

        // Step 5: look up a contact 
        if (contacts.get("Ada Lovelace") == null) {
            System.out.println("Contact not found.");
        } else {
            System.out.println(contacts.get("Ada Lovelace"));
        }

        // Step 6: print sorted list 
        ArrayList<Contact> sorted = new ArrayList<>(contacts.values()); 
        sorted.sort((a, b) -> a.getName().compareTo(b.getName()));  
        System.out.println("=== All Contacts ===");
        for (Contact entry : sorted) {
            System.out.println(entry);
        }
    } 
}
