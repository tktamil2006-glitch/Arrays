public class PerfectNumber {
    static boolean isPerfect(int n) {
        if (n <= 1) {
            return false;
        }

        int sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sum += i;
            }
        }
        return sum == n;
    }

    static void check(int n) {
        System.out.println(n + " -> " + (isPerfect(n) ? "Perfect Number" : "Not Perfect Number"));
    }

    public static void main(String[] args) {
        check(6);
        check(28);
        check(12);
    }
}
