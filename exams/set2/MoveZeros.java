import java.util.Arrays;

public class MoveZeros {
    static void moveZeros(int[] arr) {
        int pos = 0;
        for (int num : arr) {
            if (num != 0) {
                arr[pos++] = num;
            }
        }
        while (pos < arr.length) {
            arr[pos++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] a1 = {0, 1, 0, 3, 12};
        moveZeros(a1);
        System.out.println(Arrays.toString(a1));

        int[] a2 = {1, 0, 2, 0, 3};
        moveZeros(a2);
        System.out.println(Arrays.toString(a2));

        int[] a3 = {0, 0, 0, 5};
        moveZeros(a3);
        System.out.println(Arrays.toString(a3));
    }
}
