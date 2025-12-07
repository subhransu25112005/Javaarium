import java.util.Scanner;

public class SimpleCollinearCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input coordinates
        System.out.println("Enter x1 and y1:");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();

        System.out.println("Enter x2 and y2:");
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();

        System.out.println("Enter x3 and y3:");
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();

        // Check collinearity using area method
        int area = x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2);

        if (area == 0) {
            System.out.println("Yes, the points lie on a straight line.");
        } else {
            System.out.println("No, the points do not lie on a straight line.");
        }

        sc.close();
    }
}