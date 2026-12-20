package railway.design;
public class Passenger extends Person {
    private int passenger_id;
    private String gender;
    private int age;
    public Passenger(int id, String Name, String phone_number, String Email, String CNIC, int passenger_id, String gender, int age) {
        super(id, Name, phone_number, Email, CNIC);
        this.passenger_id = passenger_id;
        this.gender = gender;
        this.age = age;
    }
    public int getPassenger_id() {
        return passenger_id;
    }
    public void setPassenger_id(int passenger_id) {
        this.passenger_id = passenger_id;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void registerPassenger() {
        System.out.println("Passenger Registered");
    }
    public void loginPassenger() {
        System.out.println("Passenger Logined");
    }
    public void updateProfile(String Name, String Phone_number, String email) {
        setName(Name);
        setPhone_number(Phone_number);
        setEmail(email);
    }
    public void viewBooking() {
        System.out.println("Passenger Booking Details");
    }

    @Override
    public void display() {
        System.out.println("///---PASSENGER DETAILS---///");
        super.display();
        System.out.println("Passenger ID: " + passenger_id);
        System.out.println("Passenger Age: " + age);
        System.out.println("Gender: " + gender);
    }
}