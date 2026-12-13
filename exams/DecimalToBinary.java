public class DecimalToBinary {
    static String toBinary(int n) {
        if (n == 0) {
            return "0";
        }

        StringBuilder sb = new StringBuilder();
        while (n > 0) {
            sb.append(n % 2);
            n /= 2;
        }
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println("10 -> " + toBinary(10));
        System.out.println("25 -> " + toBinary(25));
        System.out.println("8 -> " + toBinary(8));
    }
}
