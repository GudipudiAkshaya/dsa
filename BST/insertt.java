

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

    Node insert(Node root, int num) {
        if (root == null) return new Node(num);

        if (num < root.data)
            root.left = insert(root.left, num);
        else
            root.right = insert(root.right, num);

        return root;
    }
}

class insertt {

    static void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }

    static Node delete(Node root, int x) {
        if (root == null) return null;

        if (x < root.data) {
            root.left = delete(root.left, x);
        } 
        else if (x > root.data) {
            root.right = delete(root.right, x);
        } 
        else {
            // one child or no child
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            // two children
            Node succ = succor(root);
            root.data = succ.data;
            root.right = delete(root.right, succ.data);
        }
        return root;
    }

    static Node succor(Node root) {
        Node curr = root.right;
        while (curr.left != null) {
            curr = curr.left;
        }
        return curr;
    }

    static boolean searchhh(Node root, int x) {
        if (root == null) return false;
        if (root.data == x) {
            System.out.println("found");
            return true;
        }
        if (x < root.data)
            return searchhh(root.left, x);
        else
            return searchhh(root.right, x);
    }

    static int searchceil(Node root, int x) {
        int res = -1;
        while (root != null) {
            if (root.data == x) return root.data;
            if (root.data < x) {
                root = root.right;
            } else {
                res = root.data;
                root = root.left;
            }
        }
        return res;
    }

    static int searchfloor(Node root, int x) {
        int res = -1;
        while (root != null) {
            if (root.data == x) return root.data;
            if (root.data < x) {
                res = root.data;
                root = root.right;
            } else {
                root = root.left;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();

        tree.root = tree.insert(tree.root, 10);
        tree.root = tree.insert(tree.root, 12);
        tree.root = tree.insert(tree.root, 8);
        tree.root = tree.insert(tree.root, 3);

        inorder(tree.root);

        int x = 3;
        searchhh(tree.root, x);

        tree.root = delete(tree.root, x);

        System.out.println("After deletion:");
        inorder(tree.root);

        System.out.println("Floor: " + searchfloor(tree.root, x));
        System.out.println("Ceil: " + searchceil(tree.root, x));
    }
}
