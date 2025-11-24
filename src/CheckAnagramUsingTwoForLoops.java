public class CheckAnagramUsingTwoForLoops {
    /*
    if they are the same length use one for loop
     */

    public static boolean areAnagrams(String text1, String text2) {
        if (text1 == null || text2 == null || text2.trim().isEmpty() || text1.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Input");
        }
        if (text1.length() != text2.length()) {
            return false;
        }

        int[] charOccurrence = new int[26];

        for (int i = 0; i < text1.length(); i++) {
            charOccurrence[text1.charAt(i) - 'a']++;
            charOccurrence[text2.charAt(i) - 'a']--;
        }

        for (int occur : charOccurrence) {
            if (occur > 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(areAnagrams("aann","anna"));
    }
}
