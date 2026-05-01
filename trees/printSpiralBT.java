
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class Node{
    Node left,right;
    int data;
    Node(int item){
        data=item;
    }
}
class BinaryTree{
    Node root;
    BinaryTree(){
        root =null;
    }
}
class  printSpiralBT{
    static boolean reverse=false;
    static void spiralBT(Node root){
        Stack<Integer> s=new Stack<>();
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            int count=q.size();
            for(int i=0;i<count;i++){
                Node curr=q.poll();
                if(reverse){
                    s.push(curr.data);
                }
                else{
                    System.err.println(curr.data+" ");
                }
                if(curr.left!=null) q.add(curr.left);
                if(curr.right!=null) q.add(curr.right);
            }
            if(reverse){
               while(!s.isEmpty()){
                System.out.println(s.pop());
               }
            }
            reverse=!reverse;
            System.out.println();

        }

    }
    public static void main(String[] args) {
         BinaryTree tree=new BinaryTree();
        tree.root=new Node(1);   
        tree.root.left=new Node(2);
        tree.root.left.left=new Node(3);
        tree.root.right=new Node(4);
        tree.root.left.right=new Node(5);
        tree.root.right.left=new Node(6);
        spiralBT(tree.root);
    }
}