
import java.util.Stack;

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
class iterativepreorder{
    static void preorder(Node root){
        Stack <Node> s=new Stack<Node>();
        s.push(root);
        while(!s.isEmpty()){
            Node curr=s.pop();
            System.out.println(curr.data);
            if(curr.right!=null) s.push(curr.right);
            if(curr.left!=null) s.push(curr.left);
            }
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
        preorder(tree.root);
    }
}