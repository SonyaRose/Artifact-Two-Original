package Contact;

public class Contact {
	private String contactId;
	private String firstName;
	private String lastName;
    private String phone;
    private String address;

    // Setters (adding in the required validation)
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        if (contactId == null || contactId.length() > 10) {
            throw new IllegalArgumentException("Invalid contact ID");
            }
        if (firstName == null || firstName.length() > 10) {
            throw new IllegalArgumentException("Invalid first name");
            }
        if (lastName == null || lastName.length() > 10) {
            throw new IllegalArgumentException("Invalid last name");
            }
        if (phone == null || phone.length() != 10) {
            throw new IllegalArgumentException("Invalid phone number");
            }
        if (address == null || address.length() > 30) {
            throw new IllegalArgumentException("Invalid address");
            }
        
        //Setting up the contract with info provided
        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    // Getters
    public String getContactId() { return contactId; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    

}