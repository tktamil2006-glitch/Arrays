public class SumOfDigitsSingleDigit {
    static int singleDigitSum(int n) {
        while (n >= 10) {
            int sum = 0;
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
            n = sum;
        }
        return n;
    }

    public static void main(String[] args) {
        System.out.println("9875 -> " + singleDigitSum(9875));
        System.out.println("1234 -> " + singleDigitSum(1234));
        System.out.println("999 -> " + singleDigitSum(999));
    }
}
