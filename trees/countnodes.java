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
class countnodes{
    static int nodes(Node root){
        if(root==null) return 0;
        return 1+nodes(root.left)+nodes(root.right);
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
        System.out.println(nodes(tree.root));
    }
}