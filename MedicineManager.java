
import java.util.ArrayList;
public class MedicineManager {
    ArrayList<Medicine> medicines = new ArrayList<>();
    public void addMedicine(Medicine medicine) {
        medicines.add(medicine);
        System.out.println("Medicine added successfully!");
    }
    public void viewMedicines() {
        if (medicines.isEmpty()) {
            System.out.println("No medicines available.");
        } else {
            for (Medicine medicine : medicines) {
                medicine.displayMedicine();
                System.out.println("--");
            }
        }
    }
}
