
import java.util.Scanner;

public class MedicineApp {

    public static void main(String[] args) {
        new MedicineApp().start();
    }

    public void start() {
        try (Scanner sc = new Scanner(System.in)) {
            MedicineManager manager = new MedicineManager();
            Reminder reminder = new Reminder();
            Intakeservice intake = new Intakeservice();
            manager.addMedicine(new Medicine(101, "Dolo", 10, "1 Tablet", "Morning"));
            manager.addMedicine(new Medicine(102, "Cough Syrup", 5, "5 ml", "Night"));
            manager.addMedicine(new Medicine(103, "Injection", 3, "1 Dose", "Noon"));

            manager.viewMedicines();
            System.out.print("Enter reminder time (Morning/Noon/Night): ");
            String time = sc.nextLine();

            reminder.checkReminder(manager.medicines, time);

            System.out.print("Enter medicine ID to take: ");
            int id = sc.nextInt();

            for (Medicine medicine : manager.medicines) {
                if (medicine.medicineId == id) {
                    intake.takeMedicine(medicine);
                }
            }
        }
    }
}
