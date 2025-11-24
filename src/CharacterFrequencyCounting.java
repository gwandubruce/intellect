import java.util.Arrays;

public class CharacterFrequencyCounting {

    /*
    we use an  array to track occurrences of characters in a word

    take a word
    change it to lowercase otherwise your array would be 256 if
    populate that array with occurreces using a for loop
    return the array
    indices are determined by c - 'a' or just c



     */

    public static int[] getCharacterFrequency(String word) {
        // PreProcess
        word = word.toLowerCase();

        int[] freq = new int[26]; // this is what we will populate with occurences, at the moment it is zeros

        for (char c : word.toCharArray()) {
            freq[c-'a']++;
        }

        for(int i = 0; i < freq.length ; i++){
            if(freq[i] > 0){
                System.out.println(freq[i] +":"+ (char)i);
            }
        }

        return freq;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(getCharacterFrequency("aAawBborda")));

    }
}
