import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CheckDisjointArrays {
    public static boolean areDisjoint(int[] a, int[] b) {
        if (a.length > b.length) {
            return areDisjoint(b, a);
        }

        Set<Integer> seen = new HashSet<>();
        for (int num : a) {
            seen.add(num);
        }

        for (int num : b) {
            if (seen.contains(num)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7};
        int[] b = {2, 4, 6, 8};
        System.out.println("Array 1: " + Arrays.toString(a));
        System.out.println("Array 2: " + Arrays.toString(b));
        System.out.println("Are Disjoint: " + areDisjoint(a, b));
    }
}
