/*✅ Q3. Reverse each word in a sentence

Input: "I am an educator"
Output: "I ma na rotacude"

✔ Java Program*/

public class ReverseWords {
    public static void main(String[] args) {
        String s = "I am an educator";
        String result = reverseEachWord(s);

        System.out.println(result);
    }

    public static String reverseEachWord(String s) {
        String[] words = s.split(" ");
        StringBuilder ans = new StringBuilder();

        for (String w : words) {
            StringBuilder r = new StringBuilder(w);
            ans.append(r.reverse()).append(" ");
        }
        return ans.toString().trim();
    }
}


