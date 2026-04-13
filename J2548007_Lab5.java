

import java.io.*;




public class J2548007_Lab5 {
    public static void main(String[] args) throws IOException {
        BufferedReader v = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

        Ride ride;
        bw.write("Welcome to campusRideShare - Anavadhya Devi University\n");
        bw.write("Select Ride Type (1. Bike, 2. Auto, 3. Car): ");
        bw.flush();

        int choice=Integer.parseInt(v.readLine());
        switch(choice){
            case 1:
                ride=new Bike();
                break;
            case 2:
                ride=new Auto();    
                break;
            case 3:
                ride=new Car();
                break;
            default:
                bw.write("Invalid choice. Exiting.");
                bw.flush();
                return;
        }
        bw.write("Enter Source Location: ");
        bw.flush();
        String source=v.readLine();

        bw.write("Enter Destination Location: ");
        bw.flush();
        String destination=v.readLine();
        bw.write("Enter Distance (in km): ");
        bw.flush();
        double distance=Double.parseDouble(v.readLine());

        ride.displaySummary(source, destination, distance, bw);
        bw.flush();
        
    }
}