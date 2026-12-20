package railway.design;
import java.util.ArrayList;

public class Train {
    private int trainId;
    private String trainName;
    private String trainNumber;
    private String trainType;
    private int totalCoaches;
    private String trainStatus;
    private Route trainRoute;
    private ArrayList<Train> trainList = new ArrayList<>();
    private ArrayList<Coach> coaches = new ArrayList<>();
    public Train(int trainId, String trainName, String trainNumber, String trainType) {
        this.trainId = trainId;
        this.trainName = trainName;
        this.trainType = trainType;
        this.trainNumber = trainNumber;
        this.trainStatus = "Active Train";
    }
    public int getTrainId() {
        return trainId;
    }
    public String getTrainName() {
        return trainName;
    }
    public void setTrainName(String trainName) {
        this.trainName = trainName;
    }

    public String getTrainNumber() {
        return trainNumber;
    }

    public String getTrainType() {
        return trainType;
    }
    public void setTrainType(String trainType) {
        this.trainType = trainType;
    }
    public String getTrainStatus() {
        return trainStatus;
    }
    public Route getTrainRoute(){
        return trainRoute;
    }
    public void setTrainRoute(Route trainRoute){
        this.trainRoute = trainRoute;
    }
    public ArrayList<Coach> getCoaches(){
        return coaches;
    }
    public ArrayList<Train> getTrainList(){
        return trainList;
    }
    public void addCoach(Coach coach){
        coaches.add(coach);
        totalCoaches = coaches.size();
        System.out.println("Coaches added to the Train");
    }
    public void removeCoach(int coachId){
        coaches.removeIf(
        Coach -> coach.getCoachId() ==coachId );
        totalCoaches = coaches.size();
    }
    public void displayTrainsDetails(){
        System.out.println("Train ID: " + trainId);
        System.out.println("Train Name: " + trainName);
        System.out.println("Train Number: " + trainNumber);
        System.out.println("Train Type: " + trainType);
        System.out.println("Train Status: " + trainStatus);
        System.out.println("Total Coaches: " + totalCoaches);
        if (trainRoute != 0){
            trainRoute.displayRoute();
        }
    }
    public void updateTrain(String name, String type){
        trainName = name;
        trainType = type;
        System.out.println("Train Updated");
    }
    public void deleteTrain(){
        trainStatus = "Inactive Train" ;
        System.out.println("Train Deleted");
    }
    public void changeTrainStatus(){
        System.out.println("Train Status: " + trainStatus);
    }
}
