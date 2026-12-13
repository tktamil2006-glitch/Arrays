import java.util.Arrays;

public class MinDistanceBetweenTwo {
    public static int findMinDistance(int[] arr, int x, int y) {
        int lastX = -1;
        int lastY = -1;
        int minDist = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                if (x == y && lastX != -1) {
                    minDist = Math.min(minDist, i - lastX);
                } else if (lastY != -1) {
                    minDist = Math.min(minDist, i - lastY);
                }
                lastX = i;
            } else if (arr[i] == y) {
                if (lastX != -1) {
                    minDist = Math.min(minDist, i - lastX);
                }
                lastY = i;
            }
        }

        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};
        int x = 5, y = 6;
        System.out.println("Input: " + Arrays.toString(arr) + ", X = " + x + ", Y = " + y);
        System.out.println("Minimum Distance: " + findMinDistance(arr, x, y));
    }
}
