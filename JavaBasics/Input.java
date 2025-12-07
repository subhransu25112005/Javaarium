import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter student Name\n");
            String name = sc.nextLine();
            System.out.println("Enter roll no\n");
            int roll = sc.nextInt();
            System.out.println("Enter Height");
            float h = sc.nextFloat();
            System.out.println("Name:" + name);
            System.out.println("Roll no:" + roll);
            System.out.println("Height:" + h);
        }
    }
}
