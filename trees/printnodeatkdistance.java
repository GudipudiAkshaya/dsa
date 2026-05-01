import java.util.Scanner;
class Node{
    int data;
    Node left,right;
    Node(int item){
        data=item;
        left=right=null;
    }
}
class BinaryTree{
    Node root;
    public BinaryTree() {
       root=null;}
    
}

class printnodeatkdistance{

    static void kdistance(Node root,int k){
        if(root==null)
             return ;
        if(k==0){
              System.out.println(root.data);
        }
        else{
             kdistance(root.left,k-1);
             kdistance(root.right,k-1);
            }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter K value:");
        int k=sc.nextInt(); 
           BinaryTree tree = new BinaryTree();
            tree.root=new Node(1);
            tree.root.left=new Node(2);
            tree.root.right=new Node(3);
            tree.root.left.left=new Node(4);
            tree.root.right.right=new Node(5);   
            kdistance(tree.root,k);
    }
}