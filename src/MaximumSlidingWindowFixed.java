import com.sun.xml.internal.ws.api.model.wsdl.WSDLOutput;

public class MaximumSlidingWindowFixed {

    /*
    first we can have the starting maxSum [just loop to get it]
    give this maxSum value as the starting sum for the movingSumWindow
    then from there we move one step to the right, both start and end pointers moving to the right
    the movingSumWindow(initial value is maxSum) has one element removed everytime with a new one added on the right, do not use += on the movingSum, it must be new each time
    calculate the new sum, compare and replace or keep prev sum
    return the sum
     */

    public static int findMaxSumOfSubArray(int[] inputArr, int targetWindowSize) {

        if (inputArr == null || inputArr.length < 1) {

            throw new IllegalArgumentException("Invalid input!");
        }

        int maxSum = 0, movingWindowSum;

        for (int i = 0; i < targetWindowSize; i++) {
            maxSum += inputArr[i];
        }

        movingWindowSum = maxSum;

        for (int i = targetWindowSize; i < inputArr.length; i++) {
            movingWindowSum = movingWindowSum - inputArr[i - targetWindowSize] + inputArr[i];
            maxSum = Math.max(maxSum, movingWindowSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        System.out.println(findMaxSumOfSubArray(new int[]{1, 21, 3, 4, 5}, 3));
    }
}
