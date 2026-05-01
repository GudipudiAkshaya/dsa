class Node {
    int data;
    Node left, right;
    Node(int item) {
        data = item;
        left = right = null;
    }
}

class BinaryTree {
    Node root;
    public BinaryTree() {
        root = null;
    }
}

class BinaryTreetoLinkedList {
    static Node prev = null; // keep track of previous node
    static Node head = null; // head of DLL

    static Node BTtoLL(Node root) {
        if (root == null) return null;

        // Recursively convert left subtree
        BTtoLL(root.left);

        // Process current node
        if (prev == null) {
            head = root; // first (leftmost) node becomes head
        } else {
            root.left = prev;
            prev.right = root;
        }
        prev = root; // move prev to current

        // Recursively convert right subtree
        BTtoLL(root.right);

        return head; // return head always
    }

    // Utility function to print DLL
    static void printDLL(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " ");
            curr = curr.right;
        }
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.root = new Node(10);
        tree.root.left = new Node(8);
        tree.root.left.right = new Node(3);
        tree.root.left.left = new Node(7);
        tree.root.left.left.left = new Node(6);
        tree.root.left.left.left.left = new Node(5);

        Node head = BTtoLL(tree.root);

        System.out.println("Doubly Linked List is:");
        printDLL(head);
    }
}
