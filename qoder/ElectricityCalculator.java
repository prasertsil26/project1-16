import java.util.Scanner;

public class ElectricityCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Electricity Bill Calculator");
        System.out.println("---------------------------");
        System.out.print("Enter electricity usage (kWh): ");
        
        try {
            double units = scanner.nextDouble();
            if (units < 0) {
                System.out.println("Usage cannot be negative.");
                return;
            }
            
            double totalBill = calculateBill(units);
            
            System.out.println("\nCalculation Details:");
            System.out.printf("Total Usage: %.2f kWh\n", units);
            System.out.printf("Service Charge: 50.00 Baht\n");
            System.out.printf("Total Bill: %.2f Baht\n", totalBill);
            
        } catch (Exception e) {
            System.out.println("Invalid input. Please enter a number.");
        } finally {
            scanner.close();
        }
    }

    /**
     * Calculates the electricity bill based on the following rates:
     * 0-150 units: 3.50 Baht/unit
     * 151-400 units: 4.20 Baht/unit
     * 401+ units: 5.00 Baht/unit
     * Fixed service charge: 50 Baht
     */
    public static double calculateBill(double units) {
        double bill = 0;
        double fixedServiceCharge = 50.0;

        if (units <= 150) {
            bill = units * 3.50;
        } else if (units <= 400) {
            bill = (150 * 3.50) + ((units - 150) * 4.20);
        } else {
            bill = (150 * 3.50) + (250 * 4.20) + ((units - 400) * 5.00);
        }

        return bill + fixedServiceCharge;
    }
}
