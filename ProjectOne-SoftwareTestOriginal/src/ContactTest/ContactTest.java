package ContactTest;
import Contact.Contact;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ContactTest {

	@Test
	void testContact() {
        Contact contact = new Contact("00001", "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        assertTrue(contact.getContactId().equals("00001"));
        assertTrue(contact.getFirstName().equals("Sonya"));
        assertTrue(contact.getLastName().equals("DaRosa"));
        assertTrue(contact.getPhone().equals("1234567890"));
        assertTrue(contact.getAddress().equals("9 Oregon Lane"));
    }
	
	//Testing Contact Id
	@Test
    void testContactIdToLong() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("000000000001", "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        }); }
	
	@Test
    void testContactIdNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact(null, "Sonya", "DaRosa", "1234567890", "9 Oregon Lane");
        }); }
	
	
	//Testing Contact First Name
		@Test
    void testContactFirstNameToLong() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("0001", "Sonyaaaaaaaaa", "DaRosa", "1234567890", "9 Oregon Lane");
        });}
	
	@Test
    void testContactFirstNameNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("0001", null, "DaRosa", "1234567890", "9 Oregon Lane");
        }); }
	
	
	//Testing Contact Last Name
	@Test
    void testContactLastNameToLong() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("0001", "Sonya", "DaRosaaaaaaa", "1234567890", "9 Oregon Lane");
        });}
	
	@Test
    void testContactLastNameNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("0001", "Sonya", null, "1234567890", "9 Oregon Lane");
        }); }
	
	
	//Testing Contact Phone Number
	@Test
    void testContactPhoneNumberToLong() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("0001", "Sonya", "DaRosa", "12345678999999", "9 Oregon Lane");
        });}
	
	@Test
    void testContactPhoneNumberNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("0001", "Sonya", "DaRosa", null, "9 Oregon Lane");
        });}
	
	
	//Testing Contact Address
	@Test
    void testContactAddressToLong() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("0001", "Sonya", "DaRosa", "1234567890", "12345678912345678912345678912345");
        });}
	
	@Test
    void testContactAddressNull() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
        	new Contact("0001", "Sonya", "DaRosa", "1234567890", null);
        });}
}



