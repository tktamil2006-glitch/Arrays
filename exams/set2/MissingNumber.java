public class MissingNumber {
    static int findMissing(int[] arr) {
        int n = arr.length + 1;
        int expectedSum = n * (n + 1) / 2;
        int actualSum = 0;

        for (int num : arr) {
            actualSum += num;
        }
        return expectedSum - actualSum;
    }

    public static void main(String[] args) {
        System.out.println(findMissing(new int[]{1, 2, 4, 5}));
        System.out.println(findMissing(new int[]{1, 3, 4, 5, 6}));
        System.out.println(findMissing(new int[]{2, 3, 4, 5}));
    }
}
