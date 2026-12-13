import java.util.Stack;

public class BalancedParentheses {
    static boolean isBalanced(String expr) {
        Stack<Character> stack = new Stack<>();

        for (char ch : expr.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    static void check(String expr) {
        System.out.println(expr + " -> " + (isBalanced(expr) ? "Balanced" : "Not Balanced"));
    }

    public static void main(String[] args) {
        check("{[()]}");
        check("{[(])}");
        check("((()))");
    }
}
