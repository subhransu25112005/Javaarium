import java.util.Scanner;

public class AbsValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no: ");
        int n = sc.nextInt();
        if (n < 0) {
            n = n * (-1);
        }
        System.out.println(n);
        sc.close();
    }
}
