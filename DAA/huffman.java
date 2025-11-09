package DAA;
import java.util.PriorityQueue;
import java.util.Scanner;

// Node structure for Huffman Tree
class HuffmanNode {
    int freq;
    char ch;
    HuffmanNode left, right;
}

// Comparator to order the heap by frequency (min-heap)
class MyComparator implements java.util.Comparator<HuffmanNode> {
    public int compare(HuffmanNode x, HuffmanNode y) {
        return x.freq - y.freq;
    }
}

public class huffman {

    // Recursively print Huffman codes from the tree
    public static void printCodes(HuffmanNode root, String code) {
        if (root == null)
            return;

        // If leaf node → contains character
        if (root.left == null && root.right == null)
            System.out.println(root.ch + " : " + code);

        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of characters: ");
        int n = sc.nextInt();

        char[] charArray = new char[n];
        int[] freqArray = new int[n];

        System.out.println("Enter characters and their frequencies:");

        for (int i = 0; i < n; i++) {
            System.out.print("Character " + (i + 1) + ": ");
            charArray[i] = sc.next().charAt(0);

            System.out.print("Frequency of " + charArray[i] + ": ");
            freqArray[i] = sc.nextInt();
        }

        // Priority queue (min-heap)
        PriorityQueue<HuffmanNode> pq = new PriorityQueue<>(new MyComparator());

        for (int i = 0; i < n; i++) {
            HuffmanNode node = new HuffmanNode();
            node.ch = charArray[i];
            node.freq = freqArray[i];
            node.left = null;
            node.right = null;
            pq.add(node); // Insert node into priority queue
        }

        // Construct the Huffman Tree
        while (pq.size() > 1) {
            HuffmanNode x = pq.poll(); // smallest freq
            HuffmanNode y = pq.poll(); // second smallest freq

            HuffmanNode parent = new HuffmanNode();
            parent.ch = '-';
            parent.freq = x.freq + y.freq;
            parent.left = x;
            parent.right = y;

            pq.add(parent);
        }

        // Root node
        HuffmanNode root = pq.poll();

        System.out.println("\nHuffman Codes:");
        printCodes(root, "");

        sc.close();
    }
}

