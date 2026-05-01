import java.util.ArrayList;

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

class LowestCommonAncestor {
    
    static boolean find(Node root, ArrayList<Integer> p, int n) {
        if (root == null) return false;
        
        p.add(root.data);
        if (root.data == n) return true;
        
        if (find(root.left, p, n) || find(root.right, p, n)) {
            return true;
        }
        
        p.remove(p.size() - 1);
        return false;
    }
    
    static int LCansistor(Node root, int n1, int n2) {
        ArrayList<Integer> p1 = new ArrayList<>();
        ArrayList<Integer> p2 = new ArrayList<>();
        
        if (!find(root, p1, n1) || !find(root, p2, n2)) {
            System.out.println("No common ancestor");
            return -1;
        }
        
        int i;
        for (i = 0; i < p1.size() && i < p2.size(); i++) {
            if (!p1.get(i).equals(p2.get(i))) break;
        }
        
        return p1.get(i - 1);
    }
    
    public static void main(String[] args) {
        BinaryTree tree = new BinaryTree();
        tree.root = new Node(10);
        tree.root.left = new Node(20);
        tree.root.left.left = new Node(3);
        tree.root.right = new Node(30);
        tree.root.right.right = new Node(50);
        tree.root.right.left = new Node(40);
        tree.root.right.left.left = new Node(60);
        tree.root.right.right.left = new Node(70);
        tree.root.right.right.right = new Node(80);
        
        int n1 = 60, n2 = 80;
        int lca = LCansistor(tree.root, n1, n2);
        System.out.println("Lowest Common Ancestor of " + n1 + " and " + n2 + " is: " + lca);
    }
}
