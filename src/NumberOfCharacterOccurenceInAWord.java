import java.util.HashMap;
import java.util.Map;

public class NumberOfCharacterOccurenceInAWord {

    /*

   pre-process the word,clean it a bit

    loop through the word
    add the characters in a map as Key and let the value be the occurence
    finally print [value][key]
     */

    public static void deduceNumberOfOccurencesOfACharacters(String word) {

        if (word == null || word.isEmpty() || word.trim().equals("")) {
            throw new IllegalArgumentException("The word is invalid");
        }

        word = word.toLowerCase().trim();

        HashMap<Character, Integer> characterTracker = new HashMap<>();


        // USELESS CODE
//        for (char c : word.toCharArray()) {
//            if (characterTracker.containsKey(c)) {
//                characterTracker.put(c, characterTracker.get(c) + 1);
//            } else {
//
//                characterTracker.put(c, 1);
//            }
//
//        }

        for (char c : word.toCharArray()) {
            if (Character.isLetter(c))
                characterTracker.put(c, characterTracker.getOrDefault(c, 0) + 1);
        }

        StringBuilder result = new StringBuilder();
        for (Map.Entry<Character, Integer> eachEntry : characterTracker.entrySet()) {
            result.append(eachEntry.getValue()).append(eachEntry.getKey());
        }

        System.out.println(result);

    }

    public static void main(String[] args) {
        deduceNumberOfOccurencesOfACharacters("aaauut");
    }
}
