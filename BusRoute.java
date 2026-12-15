import java.util.*;

class BusRoute {
    public static void main(String[] args) {
        LinkedList<String> stops = new LinkedList<>();

        // Add stops
        stops.addFirst("Bangalore");
        stops.addLast("Tumkur");
        stops.add(1, "Nelamangala");

        System.out.println("Bus Stops: " + stops);

        // Remove by name
        if (stops.remove("Tumkur"))
            System.out.println("Stop removed successfully");
        else
            System.out.println("Stop not found");

        // Remove by position
        stops.remove(0);
        System.out.println("First stop removed");

        // Search stop
        String search = "Nelamangala";

        if (stops.contains(search))
            System.out.println(search + " found");
        else
            System.out.println(search + " not found");

        // Display route
        System.out.println("Complete Bus Route:");
        for (String stop : stops) {
            System.out.println(stop);
        }
    }
}