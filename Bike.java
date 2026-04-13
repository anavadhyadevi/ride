import java.io.*;
class Bike implements Ride{
    
    private static final double FARE_PER_KM = 5.0;
    private static final double SPEED = 40.0;   

    @Override
    public double calculateFare(double distance) {
        return FARE_PER_KM * distance;
    }

    @Override
    public double estimateTime(double distance) {
        return distance / SPEED;
    }

    @Override
    public void displaySummary(String source, String destination, double distance, BufferedWriter bw) throws IOException {
        bw.write("Bike Ride Booked via CampusRideShare\n");
        bw.write("University: Anavadhya Devi University\n");
        bw.write("From: " + source + "\n");
        bw.write("To: " + destination + "\n");
        bw.write("Distance: " + distance + " km\n");
        bw.write("Estimated Time: " + estimateTime(distance) + " hours\n");
        bw.write("Fare: Rs. " + calculateFare(distance) + "\n");
        bw.flush();
    }
}
