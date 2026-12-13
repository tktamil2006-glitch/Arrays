import java.util.Arrays;

public class SmallestMissingPositive {
    public static int findSmallestMissingPositive(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            while (arr[i] >= 1 && arr[i] <= n && arr[arr[i] - 1] != arr[i]) {
                int targetIdx = arr[i] - 1;
                int temp = arr[i];
                arr[i] = arr[targetIdx];
                arr[targetIdx] = temp;
            }
        }

        for (int i = 0; i < n; i++) {
            if (arr[i] != i + 1) {
                return i + 1;
            }
        }

        return n + 1;
    }

    public static void main(String[] args) {
        int[] arr = {3, 4, -1, 1};
        System.out.println("Input: " + Arrays.toString(arr));
        System.out.println("Smallest Missing Positive: " + findSmallestMissingPositive(arr));
    }
}
