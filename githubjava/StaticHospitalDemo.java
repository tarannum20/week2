class Patient {

    int patientId;                      // Non-static (unique for each patient)
    String patientName;                 // Non-static
    static String hospitalName = "City Care Hospital";   // Static (shared memory)

    // Method to set patient details
    void setData(int id, String name) {
        patientId = id;
        patientName = name;
    }

    // Normal method to display data
    void showData() {
        System.out.println("Patient ID   : " + patientId);
        System.out.println("Patient Name : " + patientName);
        System.out.println("Hospital     : " + hospitalName);
    }

    // Static method to change hospital name
    static void changeHospitalName(String name) {
        hospitalName = name;
    }
}

public class StaticHospitalDemo {
    public static void main(String[] args) {

        Patient p1 = new Patient();
        Patient p2 = new Patient();

        System.out.println("---- Patient Records (Before Change) ----");

        p1.setData(101, "Rahul");
        p2.setData(102, "Priya");

        p1.showData();
        System.out.println("--------------------------");
        p2.showData();

        System.out.println("\n---- After Changing Hospital Name ----");

        // Changing static variable using static method
        Patient.changeHospitalName("Global Health Hospital");

        p1.showData();
        System.out.println("--------------------------");
        p2.showData();
    }
}
