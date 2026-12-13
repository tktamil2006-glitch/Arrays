import java.util.Arrays;

public class ClosestPairToTarget {
    public static int[] findClosestPair(int[] arr, int target) {
        int[] sorted = Arrays.copyOf(arr, arr.length);
        Arrays.sort(sorted);

        int left = 0;
        int right = sorted.length - 1;
        int bestA = sorted[left];
        int bestB = sorted[right];
        int minDiff = Math.abs(bestA + bestB - target);

        while (left < right) {
            int sum = sorted[left] + sorted[right];
            int diff = Math.abs(sum - target);

            if (diff < minDiff) {
                minDiff = diff;
                bestA = sorted[left];
                bestB = sorted[right];
            }

            if (sum < target) {
                left++;
            } else if (sum > target) {
                right--;
            } else {
                break;
            }
        }

        return new int[]{bestA, bestB};
    }

    public static void main(String[] args) {
        int[] arr = {10, 22, 28, 29, 30, 40};
        int k = 54;
        int[] pair = findClosestPair(arr, k);
        System.out.println("Input: " + Arrays.toString(arr) + ", K = " + k);
        System.out.println("Closest Pair: " + pair[0] + " + " + pair[1] + " = " + (pair[0] + pair[1]));
    }
}
