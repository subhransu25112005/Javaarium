import java.util.Scanner;

public class ThreeDigitCheak {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

        // Check if the number is a 3-digit number
        if (number >= 100 && number <= 999 || number <= -100 && number >= -999) {
            System.out.println("The number is a 3-digit number.");
        } else {
            System.out.println("The number is NOT a 3-digit number.");
        }

        scanner.close();
    }
}