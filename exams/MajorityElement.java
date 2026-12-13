import java.util.Arrays;

public class MajorityElement {
    static void findMajority(int[] arr) {
        int candidate = 0;
        int count = 0;

        for (int num : arr) {
            if (count == 0) {
                candidate = num;
            }
            count += (num == candidate) ? 1 : -1;
        }

        int verifyCount = 0;
        for (int num : arr) {
            if (num == candidate) {
                verifyCount++;
            }
        }

        if (verifyCount > arr.length / 2) {
            System.out.println(Arrays.toString(arr) + " -> " + candidate);
        } else {
            System.out.println(Arrays.toString(arr) + " -> No Majority Element");
        }
    }

    public static void main(String[] args) {
        findMajority(new int[]{3, 3, 4, 2, 3, 3, 3});
        findMajority(new int[]{2, 2, 1, 1, 1, 2, 2});
        findMajority(new int[]{1, 2, 3, 4});
    }
}
