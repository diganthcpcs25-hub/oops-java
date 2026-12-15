interface ParkingCharge {
    double calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNumber, vehicleType;
    int hours;

    VehicleParking(String no, String type, int h) {
        vehicleNumber = no;
        vehicleType = type;
        hours = h;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharge {
    TwoWheeler(String no, int h) {
        super(no, "Two Wheeler", h);
    }

    public double calculateCharge() {
        if (hours <= 2)
            return hours * 20;
        else
            return 40 + (hours - 2) * 10;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + hours);
        System.out.println("Total Charge: Rs." + calculateCharge());
    }
}

class FourWheeler extends VehicleParking implements ParkingCharge {
    FourWheeler(String no, int h) {
        super(no, "Four Wheeler", h);
    }

    public double calculateCharge() {
        if (hours <= 2)
            return hours * 50;
        else
            return 100 + (hours - 2) * 30;
    }

    public void displayParkingDetails() {
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Parking Hours: " + hours);
        System.out.println("Total Charge: Rs." + calculateCharge());
    }
}

class Main {
    public static void main(String[] args) {
        ParkingCharge p;

        p = new TwoWheeler("KA01AB1234", 4);
        p.displayParkingDetails();

        System.out.println();

        p = new FourWheeler("KA02CD5678", 3);
        p.displayParkingDetails();
    }
}