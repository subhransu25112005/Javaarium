import java.util.Scanner;

public class PointPosition {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input coordinates
        System.out.print("Enter x-coordinate: ");
        int x = scanner.nextInt();

        System.out.print("Enter y-coordinate: ");
        int y = scanner.nextInt();

        // Determine position
        if (x == 0 && y == 0) {
            System.out.println("The point lies at the origin.");
        } else if (x == 0) {
            System.out.println("The point lies on the Y-axis.");
        } else if (y == 0) {
            System.out.println("The point lies on the X-axis.");
        } else {
            System.out.println("The point lies somewhere else in the plane.");
        }

        scanner.close();
    }
}