import java.util.Arrays;

public class WaveArray {
    public static void rearrangeInWave(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n; i += 2) {
            if (i > 0 && arr[i] < arr[i - 1]) {
                swap(arr, i, i - 1);
            }
            if (i < n - 1 && arr[i] < arr[i + 1]) {
                swap(arr, i, i + 1);
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Input: " + Arrays.toString(arr));
        rearrangeInWave(arr);
        System.out.println("Wave Form: " + Arrays.toString(arr));
    }
}
