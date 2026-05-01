class Node{
    int data;
    Node left,right;
    Node(int item){
        data=item;
    }
}
class BinaryTree{
      Node root;
    public BinaryTree() {
         root=null;
    }
      
}
class Heightofbinarytree{
    static int height(Node root){
        if(root==null){
            return 0;
        }
        return Math.max(height(root.left),height(root.right))+1;
    }
    public static void main(String[] args){
        BinaryTree tree=new BinaryTree();
        tree.root=new Node(1);
        tree.root.left=new Node(2);
        tree.root.left.left=new Node(2);
        tree.root.left.left.left=new Node(2);
        int height=height(tree.root);
        System.out.println(height);
    }
}