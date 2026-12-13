import java.util.Arrays;

public class MaxCircularSubarraySum {
    public static int maxCircularSubarraySum(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }

        int totalSum = 0;
        int currMax = 0, maxSum = Integer.MIN_VALUE;
        int currMin = 0, minSum = Integer.MAX_VALUE;

        for (int num : arr) {
            totalSum += num;

            currMax = Math.max(num, currMax + num);
            maxSum = Math.max(maxSum, currMax);

            currMin = Math.min(num, currMin + num);
            minSum = Math.min(minSum, currMin);
        }

        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }

    public static void main(String[] args) {
        int[] arr = {5, -3, 5};
        System.out.println("Input: " + Arrays.toString(arr));
        System.out.println("Maximum Circular Subarray Sum: " + maxCircularSubarraySum(arr));
    }
}
