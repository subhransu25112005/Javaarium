import java.util.Scanner;

public class Elseif {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter Weather Code(1:Rainy,2:Summer,3:Spring");
            int weather = sc.nextInt();

            if (weather == 1) {
                System.out.println("Bring an umbrella.");
            } else if (weather == 2) {
                System.out.println("Wear sunglasses.");
            } else {
                System.out.println("Just go outside normally.");
            }
        }
    }
}
