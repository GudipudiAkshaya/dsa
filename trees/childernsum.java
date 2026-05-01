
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

class childernsum{
    static boolean childern(Node root){
            if(root==null){
               return true;
            }
          
              int sum=0;
                if(root.left!=null){
                      sum+=root.left.data;
                }
                if(root.right!=null){
                       sum+=root.right.data;
                }
                return (root.data==sum&&childern(root.left)&&childern(root.right));
            

    }
    public static void main(String[] args){
         BinaryTree tree = new BinaryTree();
            tree.root=new Node(1);
            tree.root.left=new Node(2);
            tree.root.right=new Node(3);
            tree.root.left.left=new Node(4);
            tree.root.right.right=new Node(5);  
            System.out.println(childern(tree.root)); 
    }
}