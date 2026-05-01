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
class leftviewofBinaryTree{
    static  int  maxlevel=0;
     static void lvoBT(Node root,int level){
       
       if(root==null){
           return ;
       }
        if(maxlevel<level){
            System.out.println(root.data);
            maxlevel=level;
        }
        
        lvoBT(root.left,level+1);
        lvoBT(root.right,level+1);
     }
    public static void main(String[] args) {
        int level=1;
        BinaryTree tree=new BinaryTree();
        tree.root=new Node(1);
      
        tree.root.left=new Node(2);
        tree.root.left.left=new Node(3);
        tree.root.right=new Node(4);
        tree.root.left.right=new Node(5);
        tree.root.right.left=new Node(6);
        lvoBT(tree.root,level);
    }
}