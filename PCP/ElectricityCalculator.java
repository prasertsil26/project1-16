import java.util.Scanner;

public class ElectricityCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter electricity usage (kWh): ");
        double units = scanner.nextDouble();
        
        double totalCost = calculateCost(units);
        
        System.out.println("Electricity usage: " + units + " units");
        System.out.printf("Total electricity bill: %.2f Baht (including 50 Baht service fee)\n", totalCost);
        
        scanner.close();
    }
    
    public static double calculateCost(double units) {
        double cost = 0;
        double serviceFee = 50.0;
        
        if (units <= 150) {
            cost = units * 3.50;
        } else if (units <= 400) {
            cost = (150 * 3.50) + ((units - 150) * 4.20);
        } else {
            cost = (150 * 3.50) + (250 * 4.20) + ((units - 400) * 5.00);
        }
        
        return cost + serviceFee;
    }
}
