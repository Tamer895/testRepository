import java.util.ArrayDeque;
import java.util.Deque;

public class PostfixEvaluation {
    // Input and intermediate arithmetic results must fit in int.
    static int evalPostfix(String expression) {
        Deque<Integer> stack = new ArrayDeque<>();
        if (expression.trim().isEmpty())
            throw new IllegalArgumentException("Empty expression");

        for (String token : expression.trim().split("\\s+")) {
            if (token.equals("+") || token.equals("-") ||
                token.equals("*") || token.equals("/")) {
                if (stack.size() < 2)
                    throw new IllegalArgumentException("Missing operands");

                int b = stack.pop();
                int a = stack.pop();

                switch (token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/":
                        if (b == 0) throw new IllegalArgumentException("Division by zero");
                        stack.push(a / b);
                        break;
                }
            } else {
                stack.push(Integer.parseInt(token));
            }
        }
        if (stack.size() != 1)
            throw new IllegalArgumentException("Invalid expression");

        return stack.pop();
    }

    public static void main(String[] args) {
        String[] tests = {"2 3 4 * +", "5 1 2 + 4 * + 3 -", "8 2 / 3 -", "1 +"};
        for (String expr : tests) {
            try {
                int result = evalPostfix(expr);
                System.out.println(expr + " = " + result);
            } catch (IllegalArgumentException e) {
                System.out.println(expr + ": " + e.getMessage());
            }
        }
    }
}
