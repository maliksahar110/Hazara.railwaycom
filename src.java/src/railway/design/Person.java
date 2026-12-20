package railway.design;
public class Person {
    private int id;
    private String Name;
    private String phone_number;
    private String email;
    private String CNIC;
    public Person(int id, String Name, String phone_number, String email, String CNIC) {
        this.id = id;
        this.Name = Name;
        this.phone_number = phone_number;
        this.email = email;
        this.CNIC = CNIC;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return Name;
    }
    public void setName(String Name) {
        this.Name = Name;
    }
    public String getPhone_number() {
        return phone_number;
    }
    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getCNIC() {
        return CNIC;
    }
    public void setCNIC(String CNIC) {
        this.CNIC = CNIC;
    }
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + Name);
        System.out.println("Phone: " + phone_number);
        System.out.println("Email: " + email);
    }
}