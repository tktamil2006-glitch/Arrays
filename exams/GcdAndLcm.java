public class GcdAndLcm {
    static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    static int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }

    static void printResult(int a, int b) {
        System.out.println(a + ", " + b + " -> GCD: " + gcd(a, b) + ", LCM: " + lcm(a, b));
    }

    public static void main(String[] args) {
        printResult(12, 18);
        printResult(15, 25);
        printResult(7, 9);
    }
}
