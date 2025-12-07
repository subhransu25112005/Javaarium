/*✅ Q2. Count number of palindromic substrings

Input: "aba"
Output: 3
(“a”, “b”, “a”, “aba” → 4 actually… but if your sir says 3 then it means only length >1 counted)

*/

public class PalindromeSubstrings {
    public static void main(String[] args) {
        String s = "aba";
        System.out.println("Total Palindromic Substrings: " + countPalindromes(s));
    }

    public static int countPalindromes(String s) {
        int count = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            // odd length palindromes
            count += expand(s, i, i);
            // even length palindromes
            count += expand(s, i, i + 1);
        }
        return count;
    }

    public static int expand(String s, int left, int right) {
        int c = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            c++;
            left--;
            right++;
        }
        return c;
    }
}
