import java.util.Scanner;

class Node {
    int id, height;
    Node left, right;

    Node(int id) {
        this.id = id;
        height = 1;
    }
}

public class CO1_AVLShipment {

    static Node root = null;

    static int height(Node n) {
        return (n == null) ? 0 : n.height;
    }

    static int getBalance(Node n) {
        return (n == null) ? 0 : height(n.left) - height(n.right);
    }

    static Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    static Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    static Node insert(Node node, int id) {

        if (node == null)
            return new Node(id);

        if (id < node.id)
            node.left = insert(node.left, id);

        else if (id > node.id)
            node.right = insert(node.right, id);

        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));

        int balance = getBalance(node);

        // LL
        if (balance > 1 && id < node.left.id)
            return rightRotate(node);

        // RR
        if (balance < -1 && id > node.right.id)
            return leftRotate(node);

        // LR
        if (balance > 1 && id > node.left.id) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // RL
        if (balance < -1 && id < node.right.id) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    static Node minValueNode(Node node) {
        Node current = node;

        while (current.left != null)
            current = current.left;

        return current;
    }

    static Node delete(Node root, int id) {

        if (root == null)
            return root;

        if (id < root.id)
            root.left = delete(root.left, id);

        else if (id > root.id)
            root.right = delete(root.right, id);

        else {

            if ((root.left == null) || (root.right == null)) {

                Node temp = null;

                if (temp == root.left)
                    temp = root.right;
                else
                    temp = root.left;

                if (temp == null) {
                    temp = root;
                    root = null;
                } else
                    root = temp;

            } else {

                Node temp = minValueNode(root.right);

                root.id = temp.id;

                root.right = delete(root.right, temp.id);
            }
        }

        if (root == null)
            return root;

        root.height = Math.max(height(root.left), height(root.right)) + 1;

        int balance = getBalance(root);

        // LL
        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        // LR
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // RR
        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        // RL
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    static boolean search(Node root, int id) {

        if (root == null)
            return false;

        if (root.id == id)
            return true;

        if (id < root.id)
            return search(root.left, id);

        return search(root.right, id);
    }

    static void inorder(Node root) {

        if (root != null) {
            inorder(root.left);
            System.out.print(root.id + " ");
            inorder(root.right);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n1.Insert Shipment");
            System.out.println("2.Delete Shipment");
            System.out.println("3.Search Shipment");
            System.out.println("4.Display Shipments");
            System.out.println("5.Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Shipment ID: ");
                    int insertId = sc.nextInt();
                    root = insert(root, insertId);
                    break;

                case 2:
                    System.out.print("Enter Shipment ID to delete: ");
                    int deleteId = sc.nextInt();
                    root = delete(root, deleteId);
                    break;

                case 3:
                    System.out.print("Enter Shipment ID to search: ");
                    int searchId = sc.nextInt();

                    if (search(root, searchId))
                        System.out.println("Shipment Found");
                    else
                        System.out.println("Shipment Not Found");

                    break;

                case 4:
                    System.out.println("Shipment Records:");
                    inorder(root);
                    System.out.println();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}