public class CheckAnagram {

    /*
    pre-process the word to lowercase, remove spaces etc
    find occurrences of letters in each word
    if occurences of each are equal , that is an anagram

     */

    public static boolean isAnagram(String word1, String word2) {
        if (word1 == null || word2 == null) {
            throw new IllegalArgumentException("Input values are null!");
        }

        word1 = word1.toLowerCase().trim();
        word2 = word2.toLowerCase().trim();

        if (word1.length() != word2.length()) {
            return false;
        }
        int[] countOccurencesArr = new int[26];
        for (char c : word1.toCharArray()) {
            countOccurencesArr[c - 'a']++;
        }
        for (char c : word2.toCharArray()) {
            countOccurencesArr[c - 'a']--;
        }
        for (int i : countOccurencesArr) {
            if (i > 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("nndnaa", "andna"));
    }

}
