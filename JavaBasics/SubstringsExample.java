public class SubstringsExample {
    public static void main(String[] args) {
        String s = "abdc";

        // Loop through all possible starting positions
        for (int i = 0; i < s.length(); i++) {
            // Loop through all possible ending positions
            for (int j = i + 1; j <= s.length(); j++) {
                System.out.println(s.substring(i, j));
            }
        }
    }
}