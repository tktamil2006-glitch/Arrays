public class FibonacciRecursion {
    static int fib(int n) {
        if (n <= 1) {
            return n;
        }
        return fib(n - 1) + fib(n - 2);
    }

    static void printSeries(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + (i < n - 1 ? " " : ""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        printSeries(5);
        printSeries(7);
        printSeries(10);
    }
}
