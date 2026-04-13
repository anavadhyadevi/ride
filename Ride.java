import java.io.*;
interface Ride{
    double calculateFare(double distance);
    double estimateTime(double distance);

    void displaySummary(String source, String destination, double distance, BufferedWriter bw) throws IOException;
}

