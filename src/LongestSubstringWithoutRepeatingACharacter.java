import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingACharacter {
    /*
    visualize
    aaaaabbbcdeeefdc
    abcddefghi

    so all the pointers left , the one that is behind, and  right the that is ahead  move in one direction
    but one, the right one moves ahead and that many times whilst left is stagnant and all this time maxLen is being decided
    so the longer left is immovable the greater the length, and this is decided by duplicates

    when a duplicate is encountered, we move left to where the duplicate is , that means we have restarted,counting one, as right - left is 0 then plus 1

    Why we need a map -> we need to know the indexes of the duplicates so we know where to move left to i.e window start to
     */


    public static int findTheLongestSubstring(String word) {

        // Always pre-process

        int left = 0;
        int maxLen = 0;
        Map<Character, Integer> windowStart = new HashMap<>();
        for (int right = 0; right < word.length(); right++) {
            char c = word.charAt(right);

            if (windowStart.containsKey(c)) {
                left = Math.max(left, windowStart.get(c) + 1); // this is where we shift left after tracking last duplicate
            }
            windowStart.put(c, right); // track duplicate indexes
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println(findTheLongestSubstring("aaaabcddavbcccabcdef"));
    }
}
