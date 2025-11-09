package DAA;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

class Item {
    int weight;
    int value;

    Item(int weight, int value) {
        this.weight = weight;
        this.value = value;
    }
}

public class fractionalknap {

    public static double fractionalKnapsack(Item[] items, int capacity) {

        // Sort items by value/weight ratio in descending order
        Arrays.sort(items, new Comparator<Item>() {
            @Override
            public int compare(Item a, Item b) {
                double r1 = (double) a.value / a.weight;
                double r2 = (double) b.value / b.weight;
                // descending order
                return Double.compare(r2, r1);
            }
        });

        double totalValue = 0.0;

        for (Item item : items) {
            if (capacity == 0)
                break;

            if (item.weight <= capacity) {
                // Take whole item
                capacity -= item.weight;
                totalValue += item.value;
            } else {
                // Take fraction of item
                totalValue += (double) item.value * capacity / item.weight;
                capacity = 0;
            }
        }

        return totalValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of items: ");
        int n = sc.nextInt();

        Item[] items = new Item[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter weight of item " + (i + 1) + ": ");
            int w = sc.nextInt();

            System.out.print("Enter value of item " + (i + 1) + ": ");
            int v = sc.nextInt();

            items[i] = new Item(w, v);
        }

        System.out.print("Enter capacity of knapsack: ");
        int capacity = sc.nextInt();

        double maxValue = fractionalKnapsack(items, capacity);

        System.out.println("\nMaximum value that can be obtained = " + maxValue);

        sc.close();
    }
}

