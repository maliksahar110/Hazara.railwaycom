package railway.design;
public class Admin extends Person {
    private int Admin_Id;
    private String username;
    private String password;

    public Admin(int id, String Name, String phone_number, String email, String CNIC, int Admin_Id, String username, String password) {
        super(id, Name, phone_number, email, CNIC);
        this.Admin_Id = Admin_Id;
        this.username = username;
        this.password = password;
    }
    public int getAdminId() {
        return Admin_Id;
    }
    public String getUsername() {
        return username;
    }
    public boolean login(String username, String password) {
        return username.equals(username) && password.equals(password);
    }
    public void addTrain(){
        System.out.println("Add Train");
    }
    public void manageSchedule(){
        System.out.println("Manage Schedule");
    }
    public void manageRoute(){
        System.out.println("Manage Route");
    }
    public void reviewSchedule(){
        System.out.println("Review Schedule");
    }
    public void display(){
        System.out.println("///---ADMIN DETAILS---///");
        super.display();
        System.out.println("Admin_Id : " + Admin_Id);
        System.out.println("Username: " + username);
    }
}
