public class StringCompressionLogic {

    /*

    pre-process the word and add validations
    so you are using a StringBuilder class
    all letters start from 1 , so count=1 at first and return to count=1 after processing one letter
    So as long as you keep seeing duplicates and the char in front is equal to the char behind increment
    else if count is more than zero append with current character

     */

    public static String compressString(String word){
        char [] stagingArr = word.toCharArray();
        int count = 1;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < stagingArr.length; i++){
            if(i + 1 < stagingArr.length && stagingArr[i] == stagingArr[i + 1]){
                count++;
            } else {
                if(count > 1){
                    sb.append(count);

                }
                sb.append(stagingArr[i]);
                count = 1;
            }
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        System.out.println(compressString("aaaaaaqqqqqb"));

    }
}
