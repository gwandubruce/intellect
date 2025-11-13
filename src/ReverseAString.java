import com.sun.xml.internal.ws.api.model.wsdl.WSDLOutput;

public class ReverseAString {

    /*

    - pre-process the input
    - change the word into a char array
    - have temp variable to use in swapping and swap
    turn the array back into a string

    Or we can use a StringBuilder, and start from the end char appending to the builder in reverse
     */

    public static String reverseAString(String stringToReverse) {

        if (stringToReverse == null || stringToReverse.trim().length() < 1) {

            throw new IllegalArgumentException("Invalid Input");
        }

        char[] stagingArray = stringToReverse.toCharArray();
        int aPointer = 0, bPointer = stagingArray.length - 1;

        while (aPointer < bPointer) {

            char temp = stagingArray[bPointer];
            stagingArray[bPointer] = stagingArray[aPointer];
            stagingArray[aPointer] = temp;

            aPointer++;
            bPointer--;
        }

        return new String(stagingArray);
    }

    // Less efficient in my opinion
    public static String reverseUsingStringBuilder(String toReverse) {

        if (toReverse == null || toReverse.isEmpty() || toReverse.trim().isEmpty()) {

            throw new IllegalArgumentException("Invalid text, cannot be reversed!");
        }

        StringBuilder result = new StringBuilder();

        for (int fromEnd = toReverse.length() - 1; fromEnd >= 0; fromEnd--) {
            result.append(toReverse.charAt(fromEnd));
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseAString("anna"));
        System.out.println(reverseUsingStringBuilder("bruce"));
    }
}
