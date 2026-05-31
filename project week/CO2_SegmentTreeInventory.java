import java.util.Scanner;

public class CO2_SegmentTreeInventory {

    static int[] arr = {120, 200, 150, 300, 250};
    static int[] tree = new int[4 * arr.length];

    static void build(int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(2 * node, start, mid);
        build(2 * node + 1, mid + 1, end);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    static int query(int node, int start, int end, int l, int r) {

        if (r < start || end < l)
            return 0;

        if (l <= start && end <= r)
            return tree[node];

        int mid = (start + end) / 2;

        return query(2 * node, start, mid, l, r)
                + query(2 * node + 1, mid + 1, end, l, r);
    }

    static void update(int node, int start, int end, int idx, int value) {

        if (start == end) {
            arr[idx] = value;
            tree[node] = value;
            return;
        }

        int mid = (start + end) / 2;

        if (idx <= mid)
            update(2 * node, start, mid, idx, value);
        else
            update(2 * node + 1, mid + 1, end, idx, value);

        tree[node] = tree[2 * node] + tree[2 * node + 1];
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        build(1, 0, arr.length - 1);

        int choice;

        do {

            System.out.println("\n1.Range Sum Query");
            System.out.println("2.Update Inventory");
            System.out.println("3.Display Inventory");
            System.out.println("4.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter start index: ");
                    int l = sc.nextInt();

                    System.out.print("Enter end index: ");
                    int r = sc.nextInt();

                    int total = query(1, 0, arr.length - 1, l, r);

                    System.out.println("Inventory Total: " + total);

                    break;

                case 2:

                    System.out.print("Enter index to update: ");
                    int idx = sc.nextInt();

                    System.out.print("Enter new inventory value: ");
                    int value = sc.nextInt();

                    update(1, 0, arr.length - 1, idx, value);

                    System.out.println("Inventory Updated");

                    break;

                case 3:

                    System.out.println("Current Inventory:");

                    for (int i = 0; i < arr.length; i++) {
                        System.out.print(arr[i] + " ");
                    }

                    System.out.println();

                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);

        sc.close();
    }
}