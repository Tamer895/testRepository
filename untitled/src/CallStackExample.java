public class CallStackExample {
    static int factorial(int n) {
        System.out.println("Enter factorial(" + n + ")");
        if (n <= 1) {
            System.out.println("Return 1");
            return 1;
        }
        int result = n * factorial(n - 1);
        System.out.println("Return " + result + " from factorial(" + n + ")");
        return result;
    }

    public static void main(String[] args) {
        int result = factorial(4);
        System.out.println("Answer: " + result);
    }
}
