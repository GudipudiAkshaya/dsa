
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
class checkforbalanced{
    static int balanced(Node root){
        if(root==null){
            return 0;
        }
        int lh=balanced(root.left);
        if(lh==-1){
            return -1;
        }
        int rh=balanced(root.right);
        if(rh==-1){
            return -1;
        }
        if(Math.abs(lh-rh)>1){
            return -1;
        }
        else{
            return Math.max(lh,rh)+1;
        }

    }
    public static void main(String[] args) {
         BinaryTree tree = new BinaryTree();
            tree.root=new Node(10);
            tree.root.left=new Node(8);
            tree.root.left.right=new Node(3);
            tree.root.left.left=new Node(7);
            tree.root.left.left.left=new Node(6);  
            tree.root.left.left.left.left=new Node(5);
            balanced(tree.root);
    }
}