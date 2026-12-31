import java.util.ArrayDeque;

public class Main {

    static boolean isBalanced(String s) {
        ArrayDeque<Character> stack = new ArrayDeque<>();

        for(char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) return false;
                char open = stack.pop();

                if (ch == ')' && open != '(') return false;
                if (ch == ']' && open != '[') return false;
                if (ch == '}' && open != '{') return false;
            }
        }
        return stack.isEmpty();

    }

    public static void main(String[] args) {
        String[] tests = {"([]{})", "([)]", "((", "{[()()]}", ""};
        for (String s : tests)
            System.out.println("'" + s + "': " + isBalanced(s));
    }
}