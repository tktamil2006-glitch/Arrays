import java.util.Arrays;

public class SortZeroOneTwo {
    static void sort012(int[] arr) {
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid] == 0) {
                swap(arr, low, mid);
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                swap(arr, mid, high);
                high--;
            }
        }
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] a1 = {0, 2, 1, 2, 0};
        sort012(a1);
        System.out.println(Arrays.toString(a1));

        int[] a2 = {2, 0, 1};
        sort012(a2);
        System.out.println(Arrays.toString(a2));

        int[] a3 = {1, 1, 0, 2, 0};
        sort012(a3);
        System.out.println(Arrays.toString(a3));
    }
}
