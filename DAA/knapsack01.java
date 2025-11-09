package DAA;
import java.util.Scanner;

public class knapsack01 {

    // Function to solve 0-1 Knapsack using Dynamic Programming
    public static int knapsack(int[] weight, int[] value, int n, int capacity) {
        int[][] dp = new int[n + 1][capacity + 1];

        // dp[i][w] represents max value for first i items with capacity w
        for (int i = 1; i <= n; i++) {
            for (int w = 1; w <= capacity; w++) {

                // If the item can be included
                if (weight[i - 1] <= w) {
                    dp[i][w] = Math.max(value[i - 1] + dp[i - 1][w - weight[i - 1]], 
                                        dp[i - 1][w]);
                } else {
                    dp[i][w] = dp[i - 1][w];  // Skip item
                }
            }
        }

        return dp[n][capacity]; // Final answer
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        int[] weight = new int[n];
        int[] value = new int[n];

        System.out.println("\nEnter weight and value of items:");
        for (int i = 0; i < n; i++) {
            System.out.print("Weight of item " + (i + 1) + ": ");
            weight[i] = sc.nextInt();
            System.out.print("Value of item " + (i + 1) + ": ");
            value[i] = sc.nextInt();
        }

        System.out.print("\nEnter capacity of knapsack: ");
        int capacity = sc.nextInt();

        int maxValue = knapsack(weight, value, n, capacity);

        System.out.println("\nMaximum value that can be obtained = " + maxValue);

        sc.close();
    }
}

