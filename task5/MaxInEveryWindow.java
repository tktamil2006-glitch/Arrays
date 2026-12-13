import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class MaxInEveryWindow {
    public static int[] maxInWindows(int[] arr, int k) {
        int n = arr.length;
        if (k <= 0 || k > n) {
            return new int[0];
        }

        int[] result = new int[n - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            while (!deque.isEmpty() && arr[deque.peekLast()] <= arr[i]) {
                deque.pollLast();
            }

            deque.offerLast(i);

            if (i >= k - 1) {
                result[i - k + 1] = arr[deque.peekFirst()];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        System.out.println("Input: " + Arrays.toString(arr) + ", K = " + k);
        System.out.println("Window Maximums: " + Arrays.toString(maxInWindows(arr, k)));
    }
}
