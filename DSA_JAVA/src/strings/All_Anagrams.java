package strings;
import java.util.*;

public class All_Anagrams {
    public static void main(String[] args) {
        
        String s = "banana";
        String p = "ana";
        
       List<Integer> result = new ArrayList<>();

        if (p.length() > s.length()) {
            System.out.println(result);
            return;
        }

        int[] pFreq = new int[26];
        int[] windowFreq = new int[26];

        // Frequency of pattern
        for (int i = 0; i < p.length(); i++) {
            pFreq[p.charAt(i) - 'a']++;
            windowFreq[s.charAt(i) - 'a']++;
        }

        if (Arrays.equals(pFreq, windowFreq)) {
            result.add(0);
        }

        // Sliding window
        for (int i = p.length(); i < s.length(); i++) {

            // Add new character
            windowFreq[s.charAt(i) - 'a']++;

            // Remove old character
            windowFreq[s.charAt(i - p.length()) - 'a']--;

            if (Arrays.equals(pFreq, windowFreq)) {
                result.add(i - p.length() + 1);
            }
        }

        System.out.println(result);
       
    }
}
