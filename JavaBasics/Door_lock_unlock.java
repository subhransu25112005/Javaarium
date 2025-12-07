import java.util.Scanner;

public class Door_lock_unlock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the door code");
        int doorCode = sc.nextInt();


        if (doorCode == 2005) {
            System.out.println("Correct code. The door is now open.");
        } else {
            System.out.println("Wrong code. The door remains closed.");
        }
        sc.close();
    }
}
