abstract class Patient {

    final String patientId;
    String name;

    Patient(String patientId, String name) {

        this.patientId = patientId;
        this.name = name;
    }

    abstract double calculateTreatmentCharge();

    void displayRecord() {

        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
    }
}


class Inpatient extends Patient {

    int days;
    double roomCharge;
    double treatmentCharge;

    Inpatient(String patientId, String name,
              int days, double roomCharge, double treatmentCharge) {

        super(patientId, name);

        this.days = days;
        this.roomCharge = roomCharge;
        this.treatmentCharge = treatmentCharge;
    }

    @Override
    double calculateTreatmentCharge() {

        return (days * roomCharge) + treatmentCharge;
    }

    @Override
    void displayRecord() {

        System.out.println("Patient Type: Inpatient");
        super.displayRecord();
    }
}


class Outpatient extends Patient {

    double consultationFee;
    double medicineCharge;

    Outpatient(String patientId, String name,
               double consultationFee, double medicineCharge) {

        super(patientId, name);

        this.consultationFee = consultationFee;
        this.medicineCharge = medicineCharge;
    }

    @Override
    double calculateTreatmentCharge() {

        return consultationFee + medicineCharge;
    }

    @Override
    void displayRecord() {

        System.out.println("Patient Type: Outpatient");
        super.displayRecord();
    }
}


public class Abstract5 {

    public static void main(String[] args) {

        Inpatient p1 = new Inpatient(
            "P101", "Arun", 3, 2000, 3000
        );

        Outpatient p2 = new Outpatient(
            "P102", "Priya", 500, 1000
        );

        System.out.println("----- INPATIENT DETAILS -----");

        p1.displayRecord();

        System.out.println("Treatment Charge: Rs."
                + p1.calculateTreatmentCharge());

        System.out.println();

        System.out.println("----- OUTPATIENT DETAILS -----");

        p2.displayRecord();

        System.out.println("Treatment Charge: Rs."
                + p2.calculateTreatmentCharge());
    }
}