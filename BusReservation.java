class BusReservation {
    boolean booked = false;

    void bookSeat(String name) {
        if (!booked) {
            System.out.println(name + " is booking seat...");
            booked = true;
            System.out.println(name + " booked successfully!");
        } else {
            System.out.println("Seat already booked for " + name);
        }
    }

    synchronized void bookSeatSync(String name) {
        if (!booked) {
            System.out.println(name + " is booking seat...");
            booked = true;
            System.out.println(name + " booked successfully!");
        } else {
            System.out.println("Seat already booked for " + name);
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    boolean sync;

    Customer(BusReservation b, String name, boolean s) {
        bus = b;
        setName(name);
        sync = s;
    }

    public void run() {
        if (sync)
            bus.bookSeatSync(getName());
        else
            bus.bookSeat(getName());
    }
}

class Main {
    public static void main(String[] args) throws Exception {

        System.out.println("Without Synchronization:");

        BusReservation b1 = new BusReservation();

        Customer c1 = new Customer(b1, "Customer 1", false);
        Customer c2 = new Customer(b1, "Customer 2", false);

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        System.out.println("\nWith Synchronization:");

        BusReservation b2 = new BusReservation();

        Customer c3 = new Customer(b2, "Customer 3", true);
        Customer c4 = new Customer(b2, "Customer 4", true);

        c3.start();
        c4.start();

        c3.join();
        c4.join();
    }
}