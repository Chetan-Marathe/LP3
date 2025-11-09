package DAA;
import java.util.Scanner;

public class fibo{

    // Recursive method to calculate Fibonacci number
    // Time Complexity: O(2^n)
    // Space Complexity: O(n)  -- due to recursion stack
    static int fibonacciRecursive(int n) {
        if (n <= 1)
            return n;
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    // Non-Recursive (Iterative) method to calculate Fibonacci number
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    static int fibonacciIterative(int n) {
        if (n <= 1)
            return n;

        int a = 0, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of n: ");
        int n = sc.nextInt();

        System.out.println("\nUsing Recursive Method: Fibonacci(" + n + ") = " + fibonacciRecursive(n));
        System.out.println("Using Iterative Method: Fibonacci(" + n + ") = " + fibonacciIterative(n));

        sc.close();
    }
}
