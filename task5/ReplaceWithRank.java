import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ReplaceWithRank {
    public static int[] replaceWithRank(int[] arr) {
        int n = arr.length;
        int[] sorted = Arrays.copyOf(arr, n);
        Arrays.sort(sorted);

        Map<Integer, Integer> rankMap = new HashMap<>();
        int rank = 1;
        for (int num : sorted) {
            if (!rankMap.containsKey(num)) {
                rankMap.put(num, rank++);
            }
        }

        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = rankMap.get(arr[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {40, 10, 20, 30};
        System.out.println("Input: " + Arrays.toString(arr));
        System.out.println("Ranked: " + Arrays.toString(replaceWithRank(arr)));
    }
}
