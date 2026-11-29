import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ValidAnagram {
    // Core Logic: Time O(n) | Space O(n)
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> freq = new HashMap<>();

        // String s ke characters ka count badhao
        for (char ch : s.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }

        // String t ke characters ka count ghatao
        for (char ch : t.toCharArray()) {
            if (!freq.containsKey(ch) || freq.get(ch) == 0) {
                return false;
            }
            freq.put(ch, freq.get(ch) - 1);
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string (s): ");
        String s = sc.nextLine();

        System.out.print("Enter second string (t): ");
        String t = sc.nextLine();

        System.out.println("Is Valid Anagram: " + isAnagram(s, t));

        sc.close();
    }
}