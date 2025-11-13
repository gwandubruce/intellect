public class NumberOfCharacterOccurenceInAWordEfficient {

    /*

    ask about capital letters and small letters , how are they treated
    - place input validations
    - process the text
    choose an array of zeros with size of total number of characters // 26 or 256
    use freq[character-'a']++ if lowercase or freq[character]++

    then loop through converting to character and freq [use traditional for loop]

     */

    private static int[] getCharacterFrequencyInAWord(String word) {

        if (word == null || word.isEmpty() || word.trim().isEmpty()) {
            throw new IllegalArgumentException("There are no characters to process!");
        }

        int[] freqArr = new int[256];
        for (char c : word.toCharArray()) {
            if (Character.isLetter(c)) {
                freqArr[c]++;
            }
        }

        return freqArr;
    }

    public static String findNumberOfOccurrencesInAWord(String word) {
        int occurenceArr[] = getCharacterFrequencyInAWord(word);
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < occurenceArr.length; i++) {
            if (occurenceArr[i] > 0) {
                result.append(occurenceArr[i] + "" + (char) i);
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(findNumberOfOccurrencesInAWord("aa@au#b#utT"));
    }
}
