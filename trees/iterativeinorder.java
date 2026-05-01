import java.util.*;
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
class iterativeinorder{
    static  void inorder(Node root){
        Stack <Node> s=new Stack <Node>();
        Node curr=root;
        while(curr!=null||s.isEmpty()){
            while(curr!=null){
                s.add(curr);
                curr=curr.left;
            }
            curr=s.pop();
            System.err.println(curr.data);
            curr=curr.right;
        }
    }
    public static void main(String[] args){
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
        inorder(tree.root);
    }
}