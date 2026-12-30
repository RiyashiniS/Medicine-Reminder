
public class Medicine {
    int medicineId;
    String medicineName;
    int stockQuantity;
    String dosage;
    String reminderTime;

    public Medicine(int medicineId, String medicineName,
                    int stockQuantity, String dosage,
                    String reminderTime) {

        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.stockQuantity = stockQuantity;
        this.dosage = dosage;
        this.reminderTime = reminderTime;
    }
    public void displayMedicine() {
        System.out.println("Medicine ID: " + medicineId);
        System.out.println("Medicine Name: " + medicineName);
        System.out.println("Stock Quantity: " + stockQuantity);
        System.out.println("Dosage: " + dosage);
        System.out.println("Reminder Time: " + reminderTime);
    }
}
