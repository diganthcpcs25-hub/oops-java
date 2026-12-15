import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String msg) {
        super(msg);
    }
}

class Reservation {
    boolean[] seats = new boolean[5];

    void reserve(int seat) throws SeatAlreadyBookedException {
        if (seat < 1 || seat > 5)
            throw new ArrayIndexOutOfBoundsException("Invalid Seat Number");

        if (seats[seat - 1])
            throw new SeatAlreadyBookedException("Seat Already Booked");

        seats[seat - 1] = true;
        System.out.println("Seat Reserved Successfully");
    }
}

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        try {
            System.out.print("Enter Seat Number (1-5): ");
            int seat = sc.nextInt();

            r.reserve(seat);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
        catch (SeatAlreadyBookedException e) {
            System.out.println(e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Incorrect Input");
        }
        finally {
            System.out.println("Transaction Completed");
        }
    }
}