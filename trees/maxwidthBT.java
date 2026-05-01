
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
class maxwidthBT{
  
    static int maxwidth(Node root){
        if(root==null){
            return 0;
        }
        Queue<Node> q=new LinkedList<>();
        q.add(root);
        int res=0;
        while(!q.isEmpty()){
            int size=q.size();
            res=Math.max(res,size);
           
            for(int i=0;i<size;i++){
                 Node curr=q.remove();
               if(curr.left!=null){
               q.add(curr.left);
            }  
              if(curr.right!=null){
                q.add(curr.right);
            } 
            }
             
        }
        return res;

    }
    public static void main(String[] args) {
         BinaryTree tree = new BinaryTree();
            tree.root=new Node(10);
            tree.root.left=new Node(8);
            tree.root.left.right=new Node(3);
            tree.root.left.left=new Node(7);
            tree.root.left.left.left=new Node(6);  
            tree.root.left.left.left.left=new Node(5);
            System.out.println(maxwidth(tree.root));
    }
}