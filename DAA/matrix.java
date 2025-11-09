package DAA;
import java.util.Scanner;

public class matrix {

    // ----------- Single Threaded Matrix Multiplication -----------
    public static int[][] multiplySingleThread(int[][] A, int[][] B, int n) {
        int[][] C = new int[n][n];

        long start = System.nanoTime();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    C[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        long end = System.nanoTime();
        System.out.println("Time (Single-threaded): " + (end - start) + " ns");

        return C;
    }

    // ----------- One Thread per Row -----------
    static class RowMultiplier extends Thread {
        int[][] A, B, C;
        int row, n;

        RowMultiplier(int[][] A, int[][] B, int[][] C, int row, int n) {
            this.A = A;
            this.B = B;
            this.C = C;
            this.row = row;
            this.n = n;
        }

        public void run() {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    C[row][j] += A[row][k] * B[k][j];
                }
            }
        }
    }

    public static int[][] multiplyThreadPerRow(int[][] A, int[][] B, int n) throws InterruptedException {
        int[][] C = new int[n][n];

        long start = System.nanoTime();

        Thread[] threads = new Thread[n];
        for (int i = 0; i < n; i++) {
            threads[i] = new RowMultiplier(A, B, C, i, n);
            threads[i].start();
        }
        for (int i = 0; i < n; i++)
            threads[i].join();

        long end = System.nanoTime();
        System.out.println("Time (Thread per Row): " + (end - start) + " ns");

        return C;
    }


    // ----------- One Thread per Cell -----------
    static class CellMultiplier extends Thread {
        int[][] A, B, C;
        int row, col, n;

        CellMultiplier(int[][] A, int[][] B, int[][] C, int row, int col, int n) {
            this.A = A;
            this.B = B;
            this.C = C;
            this.row = row;
            this.col = col;
            this.n = n;
        }

        public void run() {
            for (int k = 0; k < n; k++) {
                C[row][col] += A[row][k] * B[k][col];
            }
        }
    }

    public static int[][] multiplyThreadPerCell(int[][] A, int[][] B, int n) throws InterruptedException {
        int[][] C = new int[n][n];

        long start = System.nanoTime();

        Thread[][] threads = new Thread[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                threads[i][j] = new CellMultiplier(A, B, C, i, j, n);
                threads[i][j].start();
            }
        }

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                threads[i][j].join();

        long end = System.nanoTime();
        System.out.println("Time (Thread per Cell): " + (end - start) + " ns");

        return C;
    }


    // ----------- Main Function -----------
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of square matrix (n × n): ");
        int n = sc.nextInt();

        int[][] A = new int[n][n];
        int[][] B = new int[n][n];

        System.out.println("Enter Matrix A:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                A[i][j] = sc.nextInt();

        System.out.println("Enter Matrix B:");
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                B[i][j] = sc.nextInt();

        multiplySingleThread(A, B, n);
        multiplyThreadPerRow(A, B, n);
        multiplyThreadPerCell(A, B, n);

        sc.close();
    }
}

