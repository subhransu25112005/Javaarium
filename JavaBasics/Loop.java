/* import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number: ");
        int n = sc.nextInt();
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        System.out.println("Sum of digits is: " + sum);

    }
}
*/

/*
import java.util.Scanner;


public class Loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number: ");
        int n = sc.nextInt();
        int rev = 0;
        int rem;
        while (n > 0) {
            rem = n % 10;
            rev = rev * 10 + rem;
            n /= 10;


        }
        System.out.println("Rev is: " + rev);
    }
}

 */

import java.util.Scanner;

public class Loop {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a non-negative integer: ");
            int number = scanner.nextInt();
            long factorial = 1;

            if (number < 0) {
                System.out.println("Factorial is not defined for negative numbers.");
            } else {
                for (int i = 1; i <= number; i++) {
                    factorial *= i;
                }
                System.out.println("Factorial of " + number + " is: " + factorial);
            }
        }
    }
}