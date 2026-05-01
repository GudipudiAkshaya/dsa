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

class DiameterofBT{
    static int res=0;
    static int Diameter(Node root){
        if(root==null){
            return 0;
        }
       int lh= height(root.left);
       int rh=height(root.right);
       res=Math.max(res,lh+rh+1);
       return Math.max(lh,rh)+1;

    } 
    
    static int height(Node root){
        if(root==null){
            return 0;
        }
        return Math.max(height(root.left),height(root.right))+1;
    }

    public static void main(String[] args) {
         BinaryTree tree = new BinaryTree();
            tree.root=new Node(10);
            tree.root.left=new Node(8);
            tree.root.left.right=new Node(3);
            tree.root.left.left=new Node(7);
            tree.root.left.left.left=new Node(6);  
            tree.root.left.left.left.left=new Node(5);
            Diameter(tree.root);
    }
    }
