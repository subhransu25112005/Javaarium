import java.util.Scanner;

public class SidesOfTringle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input three sides
        System.out.print("Enter first side: ");
        int a = sc.nextInt();

        System.out.print("Enter second side: ");
        int b = sc.nextInt();

        System.out.print("Enter third side: ");
        int c = sc.nextInt();

        // Check triangle inequality
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Yes, these sides can form a triangle.");
        } else {
            System.out.println("No, these sides cannot form a triangle.");
        }

        sc.close();
    }
}