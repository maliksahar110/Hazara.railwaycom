package railway.design;

public class Station {
    private int stationId;
    private String stationName;
    private String city;
    private int platformNumber;

    public  Station(int stationId, String stationName, String city, int platformNumber) {
        this.stationId = stationId;
        this.stationName = stationName;
        this.city = city;
        this.platformNumber = platformNumber;
    }
    public int getStationId() {
        return stationId;
    }
    public String getStationName() {
        return stationName;
    }
    public String getCity() {
        return city;
    }
    public int getPlatformNumber() {
        return platformNumber;
    }
    public void setStationName(String stationName) {
        this.stationName = stationName;
    }
    public void setCity(String city) {
        this.city = city;
    }
    public void setPlatformNumber(int platformNumber) {
        this.platformNumber = platformNumber;
    }
    public void displayStationDetails() {
        System.out.println("Station ID: " + stationId);
        System.out.println("Station: " + stationName);
        System.out.println("City: " + city);
        System.out.println("Platform: " + platformNumber);
    }
    public void updateStationDetails(String stationName, String city) {
        this.stationName = stationName;
        this.city = city;
    }

}
