package DAA;
import java.util.Scanner;

public class queen {

    static final int N = 8;
    static int[][] board = new int[N][N];

    // Function to check if a queen can be placed safely
    static boolean isSafe(int row, int col) {

        // Check row on left side
        for (int i = 0; i < col; i++)
            if (board[row][i] == 1)
                return false;

        // Check upper-left diagonal
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--)
            if (board[i][j] == 1)
                return false;

        // Check lower-left diagonal
        for (int i = row, j = col; i < N && j >= 0; i++, j--)
            if (board[i][j] == 1)
                return false;

        return true;
    }

    // Function to solve using Backtracking
    static boolean solve(int col) {
        if (col >= N)  // All queens placed
            return true;

        for (int row = 0; row < N; row++) {
            if (board[row][col] == 1)  // Skip if queen already placed by user
                return solve(col + 1);

            if (isSafe(row, col)) {
                board[row][col] = 1;  // Place queen

                if (solve(col + 1))   // Recur for next column
                    return true;

                board[row][col] = 0;  // Backtrack
            }
        }
        return false;
    }

    // Print final board
    static void printBoard() {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++)
                System.out.print(board[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row (0-7) for the first queen: ");
        int r = sc.nextInt();
        System.out.print("Enter column (0-7) for the first queen: ");
        int c = sc.nextInt();

        // Place first queen
        board[r][c] = 1;

        if (solve(0)) {
            System.out.println("\nFinal 8-Queens Solution:");
            printBoard();
        } else {
            System.out.println("No solution possible with this initial placement.");
        }

        sc.close();
    }
}

