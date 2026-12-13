import java.util.Arrays;

public class ArrayRotation {
    static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    static void rotateRight(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    public static void main(String[] args) {
        int[] a1 = {1, 2, 3, 4, 5};
        rotateRight(a1, 2);
        System.out.println(Arrays.toString(a1));

        int[] a2 = {10, 20, 30, 40};
        rotateRight(a2, 1);
        System.out.println(Arrays.toString(a2));

        int[] a3 = {1, 2, 3, 4, 5, 6};
        rotateRight(a3, 3);
        System.out.println(Arrays.toString(a3));
    }
}
