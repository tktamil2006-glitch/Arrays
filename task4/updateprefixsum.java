public class updateprefixsum {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};
        int n = arr.length;
        int[] prefix = new int[n];

        arr[2] = 20;

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int l = 1;
        int r = 3;

        int sum = prefix[r];

        if (l > 0) {
            sum = sum - prefix[l - 1];
        }

        System.out.println("Updated Prefix Sum:");

        for (int x : prefix) {
            System.out.print(x + " ");
        }

        System.out.println("\nRange Sum: " + sum);
    }
}