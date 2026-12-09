public class Sortedarray {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 4, 5};
        boolean sorted = true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                sorted = false;
                break;
            }
        }

        if (sorted)
            System.out.println("Array is sorted");
        else
            System.out.println("Array is not sorted");
    }
}

// TC: O(n) worst case
// SC: O(1)