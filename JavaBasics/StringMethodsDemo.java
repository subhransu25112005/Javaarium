import java.util.Scanner;

public class StringMethodsDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");

        // Explicitly create String object using 'new' keyword
        String str = sc.nextLine();

        System.out.println("\n--- String Methods Demonstration ---");

        // 1. length()
        System.out.println("Length: " + str.length());

        // 2. charAt()
        if (!str.isEmpty()) {
            System.out.println("First character (charAt(0)): " + str.charAt(0));
        }

        // 3. substring()
        if (str.length() >= 4) {
            System.out.println("Substring (0,4): " + str.substring(0, 4));
        }

        // 4. equals()
        System.out.println("Equals 'hello': " + str.equals("hello"));

        // 5. compareTo()
        System.out.println("CompareTo 'apple': " + str.compareTo("apple"));

        // 6. toLowerCase()
        System.out.println("Lowercase: " + str.toLowerCase());

        // 7. toUpperCase()
        System.out.println("Uppercase: " + str.toUpperCase());

        // 8. trim()
        String strWithSpaces = "   " + str + "   ";
        System.out.println("Trimmed: '" + strWithSpaces.trim() + "'");

        // 9. contains()
        System.out.println("Contains 'a': " + str.contains("a"));

        // 10. startsWith()
        System.out.println("Starts with 'He': " + str.startsWith("He"));

        // 11. endsWith()
        System.out.println("Ends with 'lo': " + str.endsWith("lo"));

        // 12. indexOf()
        System.out.println("Index of 'a': " + str.indexOf("a"));

        // 13. replace()
        System.out.println("Replace 'a' with '@': " + str.replace("a", "@"));

        // 14. split()
        String[] words = str.split(" ");
        System.out.println("Split by spaces:");
        for (String word : words) {
            System.out.println(" - " + word);
        }

        // 15. join()
        String joined = String.join("-", words);
        System.out.println("Joined with '-': " + joined);

        sc.close();
    }
}