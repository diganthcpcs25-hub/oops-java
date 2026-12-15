import java.util.*;

class Placement {
    String usn, name, branch;
    double cgpa;

    Placement(String u, String n, String b, double c) {
        usn = u;
        name = n;
        branch = b;
        cgpa = c;
    }

    void display() {
        System.out.println(usn + " " + name + " " + branch + " " + cgpa);
    }
}

class Main {
    public static void main(String[] args) {

        ArrayList<Placement> list = new ArrayList<>();
        HashMap<String, Placement> map = new HashMap<>();

        // Register students
        Placement s1 = new Placement("101", "Rahul", "CSE", 8.5);
        Placement s2 = new Placement("102", "Ravi", "ISE", 9.0);

        list.add(s1);
        list.add(s2);

        map.put(s1.usn, s1);
        map.put(s2.usn, s2);

        // Search by USN
        String search = "101";

        if (map.containsKey(search)) {
            System.out.println("Student Found:");
            map.get(search).display();
        } else {
            System.out.println("Student Not Found");
        }

        // Remove student
        String remove = "102";

        if (map.containsKey(remove)) {
            Placement s = map.remove(remove);
            list.remove(s);
            System.out.println("Student Removed Successfully");
        } else {
            System.out.println("Student Not Found");
        }

        // Display all students using Iterator
        System.out.println("\nAll Registered Students:");

        Iterator<Placement> i = list.iterator();

        while (i.hasNext()) {
            i.next().display();
        }
    }
}