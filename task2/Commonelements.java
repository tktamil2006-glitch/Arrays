public class Commonelements {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        int[] b = {3, 4, 5, 6, 7};

        System.out.print("Common elements: ");

        for (int i = 0; i < a.length; i++) {
            boolean found = false;
            boolean duplicate = false;

            for (int j = 0; j < b.length; j++) {
                if (a[i] == b[j]) {
                    found = true;
                    break;
                }
            }

            for (int k = 0; k < i; k++) {
                if (a[i] == a[k]) {
                    duplicate = true;
                    break;
                }
            }

            if (found && !duplicate) {
                System.out.print(a[i] + " ");
            }
        }
    }
}

// TC: O(n*m + n^2)
// SC: O(1)