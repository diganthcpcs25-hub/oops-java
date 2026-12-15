import java.io.BufferedReader;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    T1 patientID;
    T2 doctorAssigned;

    void addRecord(T1 id, T2 doctor) {
        patientID = id;
        doctorAssigned = doctor;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);
    }
}

class Main {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        PatientRecord<String, String> p1 = new PatientRecord<>();
        PatientRecord<String, String> p2 = new PatientRecord<>();

        System.out.println("Enter Alphanumeric Patient ID:");
        String id1 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String d1 = br.readLine();

        p1.addRecord(id1, d1);

        System.out.println("\nEnter Numeric Patient ID:");
        String id2 = br.readLine();

        System.out.println("Enter Doctor Name:");
        String d2 = br.readLine();

        p2.addRecord(id2, d2);

        System.out.println("\nPatient Records:");

        p1.displayRecord();
        System.out.println();

        p2.displayRecord();
    }
}