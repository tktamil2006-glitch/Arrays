import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MaxOccurringElement {
    public static int findMaxOccurring(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int maxCount = 0;
        int bestElement = Integer.MAX_VALUE;

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int val = entry.getKey();
            int count = entry.getValue();
            if (count > maxCount || (count == maxCount && val < bestElement)) {
                maxCount = count;
                bestElement = val;
            }
        }

        return bestElement;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 4, 3, 2, 4, 2};
        System.out.println("Input: " + Arrays.toString(arr));
        System.out.println("Maximum Occurring Element: " + findMaxOccurring(arr));
    }
}
