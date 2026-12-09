public class largestconsecutive {
     public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2, 5};
        int max = 0, start = 0;

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int count = 1;

            while (true) {
                boolean found = false;

                for (int j = 0; j < arr.length; j++) {
                    if (arr[j] == num + 1) {
                        num++;
                        count++;
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    break;
                }
            }

            if (count > max) {
                max = count;
                start = arr[i];
            }
        }

        System.out.print("Longest Consecutive Sequence: ");

        for (int i = 0; i < max; i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(start + i);
        }

        System.out.println("\nLength: " + max);
    }
}
