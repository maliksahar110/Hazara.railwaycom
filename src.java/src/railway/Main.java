package railway;
import railway.design.*;


public class Main {
    public static void main(String[] args) {
        Passenger P1 = new Passenger(1,"Ali", "03121577", "aliamin@gmail.com", "101",12,"Male", 22);
        Admin A1 = new Admin(2,"Ahmed", "0332456577", "amin@gmail.com", "1310189880345",54, "Admin202", "1231");

        A1.display();
        P1.display();
        System.out.println(" " + P1.getAge());
    }
}
