public class rangesumarray {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        int n = arr.length;
        int[] prefix = new int[n];

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int[][] queries = {{1, 3}, {0, 2}, {2, 4}};

        for (int[] q : queries) {
            int l = q[0];
            int r = q[1];

            int sum = prefix[r];

            if (l > 0) {
                sum = sum - prefix[l - 1];
            }

            System.out.println(sum);
        }
    }
}
