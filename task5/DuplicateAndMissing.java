import java.util.Arrays;

public class DuplicateAndMissing {
    public static int[] findDuplicateAndMissing(int[] arr) {
        int n = arr.length;
        int i = 0;

        while (i < n) {
            int correctIdx = arr[i] - 1;
            if (arr[i] >= 1 && arr[i] <= n && arr[i] != arr[correctIdx]) {
                int temp = arr[i];
                arr[i] = arr[correctIdx];
                arr[correctIdx] = temp;
            } else {
                i++;
            }
        }

        for (i = 0; i < n; i++) {
            if (arr[i] != i + 1) {
                return new int[]{arr[i], i + 1};
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 4, 5};
        System.out.println("Input: " + Arrays.toString(arr));
        int[] res = findDuplicateAndMissing(arr);
        System.out.println("Duplicate: " + res[0] + ", Missing: " + res[1]);
    }
}
