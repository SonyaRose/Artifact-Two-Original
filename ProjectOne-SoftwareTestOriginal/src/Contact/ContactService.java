package Contact;

import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    // Add a new contact if the ID is unique
    public void addContact(Contact contact) {
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
        contacts.put(contact.getContactId(), contact);
    }

    // Delete a contact by ID
    public void deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found");
        }
        contacts.remove(contactId);
    }

    // UPDATE CONTACT FIELDS
    // Retrieve contact by ID
    public Contact getContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found");
        }
        return contacts.get(contactId);
    }
    
    //First Name
    public void updateFirstName(String contactId, String firstName) {
        Contact contact = getContact(contactId);
        contact = new Contact(contact.getContactId(), firstName, contact.getLastName(), contact.getPhone(), contact.getAddress());
        contacts.put(contactId, contact);
    }
    
    //Last Name
    public void updateLastName(String contactId, String lastName) {
        Contact contact = getContact(contactId);
        contact = new Contact(contact.getContactId(), contact.getFirstName(), lastName, contact.getPhone(), contact.getAddress());
        contacts.put(contactId, contact);
    }

    //Phone Number
    public void updatePhone(String contactId, String phone) {
        Contact contact = getContact(contactId);
        contact = new Contact(contact.getContactId(), contact.getFirstName(), contact.getLastName(), phone, contact.getAddress());
        contacts.put(contactId, contact);
    }
    
    //Address
    public void updateAddress(String contactId, String address) {
        Contact contact = getContact(contactId);
        contact = new Contact(contact.getContactId(), contact.getFirstName(), contact.getLastName(), contact.getPhone(), address);
        contacts.put(contactId, contact);
    }
}
