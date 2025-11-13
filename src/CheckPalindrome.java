public class CheckPalindrome {

    /*

    preprocess the input and add validation
    have two pointers on the text input one at the end and another on the start of the string
    move them simultaneously one towards each other and compare them
    if not equal immediately return as false- not palindrome
    ask what will happen if we have symbols like @ or #?
    if the loop finishes without return false then it is a palindrome

     */

    public static boolean isPalindrome(String word) {

        if (word == null || word.isEmpty() || word.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Input");
        }
        int aPointer = 0, bPointer = word.length() - 1;

        while (aPointer < bPointer) {

            if (word.charAt(aPointer) != word.charAt(bPointer)) {
                return false;
            }

            aPointer++;
            bPointer--;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("dannad"));
    }
}
