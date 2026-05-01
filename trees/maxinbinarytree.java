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
            root=null;
        }
    }
class maxinbinarytree{
         static int max(Node root){
               if(root==null){
                return 0;
               }
               else{
                return Math.max(root.data,Math.max(max(root.left),max(root.right)));
               }
         }
    public static void main(String[] args) {
            BinaryTree tree=new BinaryTree();
            tree.root=new Node(1);
            tree.root.left=new Node(2);
            tree.root.left.left=new Node(2);
            tree.root.right=new Node(2);
            tree.root.left.right=new Node(2);
            tree.root.right.left=new Node(2);
            int k=max(tree.root);
            System.out.println(k);

    }
}