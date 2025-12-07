// Q1. Convert characters of string to uppercase, lowercase & reverse

/*Input: "physics"
Task: Print its UPPERCASE, lowercase, and reverse.

✔ Java Program*/

public class StringConversions {
    public static void main(String[] args) {
        String s = "physics";

        System.out.println("Original: " + s);
        System.out.println("Uppercase: " + s.toUpperCase());
        System.out.println("Lowercase: " + s.toLowerCase());

        // reverse
        String rev = "";
        for (int i = s.length() - 1; i >= 0; i--) {
            rev += s.charAt(i);
        }
        System.out.println("Reversed: " + rev);
    }
}

