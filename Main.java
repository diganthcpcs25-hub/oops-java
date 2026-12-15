interface ParkingCharge {
    double calculateCharge();
}

class VehicleParking {
    String vehicleNumber;
    String vehicleType;
    int parkingHours;

    public VehicleParking(String vehicleNumber, String vehicleType, int parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

// Two Wheeler
class TwoWheeler extends VehicleParking implements ParkingCharge {

    public TwoWheeler(String number, int hours) {
        super(number, "Two Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2)
            return parkingHours * 20;
        else
            return 40 + (parkingHours - 2) * 10;
    }

    public void display() {
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs." + calculateCharge());
    }
}

// Four Wheeler
class FourWheeler extends VehicleParking implements ParkingCharge {

    public FourWheeler(String number, int hours) {
        super(number, "Four Wheeler", hours);
    }

    public double calculateCharge() {
        if (parkingHours <= 2)
            return parkingHours * 50;
        else
            return 100 + (parkingHours - 2) * 30;
    }

    public void display() {
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Parking Hours: " + parkingHours);
        System.out.println("Total Charge: Rs." + calculateCharge());
    }
}

// Main Class
public class Main {
    public static void main(String[] args) {

        TwoWheeler parkingref;

        parkingref = new TwoWheeler("KA-03-AB-1234", 5);

        System.out.println("TWO WHEELER DETAILS");
        parkingref.display();

        FourWheeler parkingref2;

        parkingref2 = new FourWheeler("KA-03-CD-5678", 5);

        System.out.println("\nFOUR WHEELER DETAILS");
        parkingref2.display();
    }
}