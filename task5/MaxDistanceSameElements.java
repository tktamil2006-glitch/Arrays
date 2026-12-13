import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MaxDistanceSameElements {
    public static int maxDistance(int[] arr) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        int maxDist = 0;

        for (int i = 0; i < arr.length; i++) {
            if (firstIndex.containsKey(arr[i])) {
                maxDist = Math.max(maxDist, i - firstIndex.get(arr[i]));
            } else {
                firstIndex.put(arr[i], i);
            }
        }

        return maxDist;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 1, 4, 1};
        System.out.println("Input: " + Arrays.toString(arr));
        System.out.println("Maximum Distance: " + maxDistance(arr));
    }
}
