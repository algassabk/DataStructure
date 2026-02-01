public class ExpressionBalancer {

    private static boolean isOpening(char c) {
        return c == '(' || c == '{' || c == '[';
    }

    private static boolean isClosing(char c) {
        return c == ')' || c == '}' || c == ']';
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }

    public static boolean isBalanced(String exp) {
        SingleArrayStack stack = new SingleArrayStack(exp.length());

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);

            if (isOpening(c)) {
                stack.push(c);
            }
            else if (isClosing(c)) {
                if (stack.isEmpty()) {
                    return false;
                }
                char open = stack.pop();
                if (!matches(open, c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isBalanced("{[()]}"));        // true
        System.out.println(isBalanced("{[(])}"));        // false
        System.out.println(isBalanced("((a+b)*[c])"));   // true
        System.out.println(isBalanced(")("));            // false
    }
}

