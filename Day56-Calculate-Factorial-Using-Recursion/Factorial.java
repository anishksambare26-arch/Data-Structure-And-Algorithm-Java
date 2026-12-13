public class Factorial {

    // Recursive method
    static long factorial(int n) {
        // Base Case - Most Important
        if (n == 0 || n == 1) {
            return 1;
        }
        // Recursive Call
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println("Factorial of " + n + " is: " + factorial(n));

        // Try with other numbers
        System.out.println("Factorial of 0 is: " + factorial(0));
        System.out.println("Factorial of 6 is: " + factorial(6));
    }
}
