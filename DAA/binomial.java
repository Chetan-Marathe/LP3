package DAA;
import java.util.Scanner;

public class binomial {

    // Function to generate binomial coefficients using DP
    public static int[][] generateBinomialCoefficients(int n) {

        int[][] C = new int[n + 1][n + 1];

        // Fill the DP table
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= i; j++) {

                // Base cases
                if (j == 0 || j == i)
                    C[i][j] = 1;
                else
                    // Recurrence relation: C(n, k) = C(n-1, k-1) + C(n-1, k)
                    C[i][j] = C[i - 1][j - 1] + C[i - 1][j];
            }
        }
        return C;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n (size of binomial triangle): ");
        int n = sc.nextInt();

        int[][] result = generateBinomialCoefficients(n);

        System.out.println("\nBinomial Coefficients (Pascal's Triangle):");
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= i; j++)
                System.out.print(result[i][j] + " ");
            System.out.println();
        }

        sc.close();
    }
}

