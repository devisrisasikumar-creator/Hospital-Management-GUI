import java.util.ArrayList;

public class PatientManager {
    private ArrayList<Patient> patients;

    public PatientManager() {
        patients = new ArrayList<>();
    }

    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    public ArrayList<Patient> getAllPatients() {
        return patients;
    }

    public Patient searchPatient(String patientId) {
        for (Patient patient : patients) {
            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                return patient;
            }
        }
        return null;
    }

    public boolean deletePatient(String patientId) {
        Patient patient = searchPatient(patientId);

        if (patient != null) {
            patients.remove(patient);
            return true;
        }

        return false;
    }
}