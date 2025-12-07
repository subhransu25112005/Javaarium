import java.util.Scanner;

public class Greeting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Time in hour");
        int time = sc.nextInt();
        sc.close();
        if (time >= 12) {
            int i = 3;
            while (i > 0) {
                System.out.println(i);
                i--;
            }
            System.out.println("HAPPY BIRTHDAY TO YOU");
            System.out.println("May your birthday be a symphony of laughter\n a canvas of dreams\n  and a spark that lights up the year ahead. Dance through the day like the universe is playing your favorite song.");
        }
    }
}
