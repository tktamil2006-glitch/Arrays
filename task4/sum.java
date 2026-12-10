public class sum {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};

        int l = 1;
        int r = 3;
        int sum = 0;

        for (int i = l; i <= r; i++) {
            sum = sum + arr[i];
        }

        System.out.println(sum);
    }
}
