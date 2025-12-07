import java.util.Scanner;

public class Profit_Loss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input cost price and selling price
        System.out.print("Enter Cost Price (CP): ");
        double cp = sc.nextDouble();

        System.out.print("Enter Selling Price (SP): ");
        double sp = sc.nextDouble();

        // Calculate and display result
        if (sp > cp) {
            double profit = sp - cp;
            System.out.println("Profit of ₹" + profit);
        } else if (cp > sp) {
            double loss = cp - sp;
            System.out.println("Loss of ₹" + loss);
        } else {
            System.out.println("No profit, no loss.");
        }

        sc.close();
    }
}
