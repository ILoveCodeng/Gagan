import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
    private T1 patientID;
    private T2 doctorAssigned;

    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);
    }
}

public class HospitalPatientRecordDemo {
    public static void main(String[] args) throws IOException {
        BufferedReader reader =
                new BufferedReader(new InputStreamReader(System.in));

        PatientRecord<String, String> patient1 = new PatientRecord<>();
        PatientRecord<String, String> patient2 = new PatientRecord<>();

        System.out.print("Enter alphanumeric patient ID: ");
        String id1 = reader.readLine();
        System.out.print("Enter doctor name: ");
        String doctor1 = reader.readLine();
        patient1.addRecord(id1, doctor1);

        System.out.print("Enter numeric patient ID: ");
        String id2 = reader.readLine(); // Stored as a String
        System.out.print("Enter doctor name: ");
        String doctor2 = reader.readLine();
        patient2.addRecord(id2, doctor2);

        System.out.println("\nPatient Records");
        patient1.displayRecord();
        System.out.println();
        patient2.displayRecord();
    }
}
