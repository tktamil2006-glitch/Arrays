import java.util.Arrays;

public class MaxSumNonAdjacent {
    public static int maxSumNonAdjacent(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }

        int include = arr[0];
        int exclude = 0;

        for (int i = 1; i < arr.length; i++) {
            int newInclude = exclude + arr[i];
            int newExclude = Math.max(include, exclude);
            include = newInclude;
            exclude = newExclude;
        }

        return Math.max(include, exclude);
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 7, 10};
        System.out.println("Input: " + Arrays.toString(arr));
        System.out.println("Maximum Non-Adjacent Sum: " + maxSumNonAdjacent(arr));
    }
}
