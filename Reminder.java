
import java.util.ArrayList;
public class Reminder {
    public void checkReminder(ArrayList<Medicine> medicines, String currentTime) {
        for (Medicine medicine : medicines) {
            if (medicine.reminderTime.equalsIgnoreCase(currentTime)) {
                System.out.println("Medicine Reminder!");
                System.out.println("Take: " + medicine.medicineName);
                System.out.println("Dosage: " + medicine.dosage);
                System.out.println("Time: " + medicine.reminderTime);
            }
        }
    }
}
