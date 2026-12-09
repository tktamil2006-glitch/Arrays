public class missingproduct1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 5, 6, 7};
        int n = 7;

        long expected = (long) n * (n + 1) / 2;
        long actual = 0;

        for (int num : arr) {
            actual += num;
        }

        System.out.println("Missing ID: " + (expected - actual));
    }
}
