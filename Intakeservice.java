
public class Intakeservice {
    public void takeMedicine(Medicine medicine) {
        if (medicine.stockQuantity > 0) {
            medicine.stockQuantity--;
            System.out.println("Medicine taken successfully!");
            System.out.println("Medicine Name: " + medicine.medicineName);
            System.out.println("Remaining Stock: " + medicine.stockQuantity);
        } else {
            System.out.println("Medicine is out of stock!");
        }
    }
}
