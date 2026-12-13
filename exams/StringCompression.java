public class StringCompression {
    static String compress(String s) {
        if (s.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                sb.append(s.charAt(i - 1)).append(count);
                count = 1;
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println("aaabbccccd -> " + compress("aaabbccccd"));
        System.out.println("aabbcc -> " + compress("aabbcc"));
        System.out.println("abcd -> " + compress("abcd"));
    }
}
