import java.util.Arrays;

public class MaxSumCircularRotation {
    public static long maxRotationSum(int[] arr) {
        int n = arr.length;
        if (n == 0) {
            return 0;
        }

        long arraySum = 0;
        long currVal = 0;

        for (int i = 0; i < n; i++) {
            arraySum += arr[i];
            currVal += (long) i * arr[i];
        }

        long maxVal = currVal;

        for (int i = 0; i < n - 1; i++) {
            currVal = currVal - arraySum + (long) n * arr[i];
            if (currVal > maxVal) {
                maxVal = currVal;
            }
        }

        return maxVal;
    }

    public static void main(String[] args) {
        int[] arr = {8, 3, 1, 2};
        System.out.println("Input: " + Arrays.toString(arr));
        System.out.println("Maximum Sum over Rotations: " + maxRotationSum(arr));
    }
}
