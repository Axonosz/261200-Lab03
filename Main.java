public class Main {
    public static void main(String[] args) {
        Patient  jaifoo = new Patient(1,"Jai Foofong",2006,3000,2000.5);
        System.out.println(jaifoo.getDetails(2026));

        int currentYear = 2026;

        // Test valid patient
        Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
        System.out.println(validPt.getDetails(currentYear));

        // Test invalid patient
        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
        System.out.println(invalidPt.getDetails(currentYear));

        // Test invalid currentYear
        currentYear = 1026;
        System.out.println(validPt.getDetails(currentYear));

        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());
    }
}
