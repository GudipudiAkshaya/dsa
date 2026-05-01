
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
class serialization{
    static void serial(Node root,ArrayList<Integer> arr){
        if(root==null){
            arr.add(-1);
            return;
        }
        arr.add(root.data);
        serial(root.left, arr);
        serial(root.right,arr);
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
        ArrayList<Integer> arr=new ArrayList<>();
        serial(tree.root,arr);
        for(int i=0;i<arr.size();i++){
            System.out.println(arr.get(i));
        }
    }
}