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


class sizeofbinarytree{
       static int sizeofBT(Node root){
           if(root==null){
               return 0;
           }
           else{
                return 1+sizeofBT(root.left)+sizeofBT(root.right);
           }
       }
    public static void main(String[] args){ 
           BinaryTree tree = new BinaryTree();
            tree.root=new Node(1);
            tree.root.left=new Node(2);
            tree.root.right=new Node(3);
            tree.root.left.left=new Node(4);
            tree.root.right.right=new Node(5); 
            int k=sizeofBT(tree.root);
            System.out.println(k);
    }
}