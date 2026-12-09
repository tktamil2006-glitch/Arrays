import java.util.HashSet;

public class largestconsecutive1 {
    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2, 5};
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        int max = 0, start = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }

                if (count > max) {
                    max = count;
                    start = num;
                }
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
