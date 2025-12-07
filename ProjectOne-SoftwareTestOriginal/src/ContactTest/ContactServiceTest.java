package ContactTest;
import Contact.Contact;
import Contact.ContactService;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {
	
	private ContactService testList;
  
    //Starting with the Contact List
	@BeforeEach
    void setUp() {
    	testList = new ContactService();
    }
    
    //Test Unique Id
	@Test
    void testAddContactWithUniqueId() {
        Contact contact = new Contact("00001", "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        testList.addContact(contact);
        assertEquals(contact, testList.getContact("00001"));
    }
    
 // Testing Duplicate Id
    @Test
    void testAddContactWithDuplicateId() {
        Contact contact1 = new Contact("00001", "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        Contact contact2 = new Contact("00001", "Cat", "Keckles", "0987654321", "10 Rolland St");
        testList.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> testList.addContact(contact2));
    }

    // Test Deleting Contact By Id
    @Test
    void testDeleteContactById() {
        Contact contact = new Contact("00001", "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        testList.addContact(contact);
        testList.deleteContact("00001");
        assertThrows(IllegalArgumentException.class, () -> testList.getContact("00001"));
    }

    // Test Updating Customer's First Name
    @Test
    void testUpdateFirstName() {
        Contact contact = new Contact("00001", "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        testList.addContact(contact);
        testList.updateFirstName("00001", "Sophia");
        assertEquals("Sophia", testList.getContact("00001").getFirstName());
    }

    // Test Updating Customer's Last Name
    @Test
    void testUpdateLastName() {
        Contact contact = new Contact("00001", "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        testList.addContact(contact);
        testList.updateLastName("00001", "Kecks");
        assertEquals("Kecks", testList.getContact("00001").getLastName());
    }

    // Test Updating Customer's Number
    @Test
    void testUpdatePhone() {
        Contact contact = new Contact("00001", "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        testList.addContact(contact);
        testList.updatePhone("00001", "0987654321");

        assertEquals("0987654321", testList.getContact("00001").getPhone());
    }

    // Test Updating Customer's Address
    @Test
    void testUpdateAddress() {
        Contact contact = new Contact("00001", "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        testList.addContact(contact);
        testList.updateAddress("00001", "10 Maple St");

        assertEquals("10 Maple St", testList.getContact("00001").getAddress());
    }
}
