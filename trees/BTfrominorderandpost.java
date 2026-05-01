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
class BTfrominorderandpost{
    static int index=0;
   static Node BTconstruction(int[] inorder,int[] preorder,int start,int end){
        if(start>end) return null;
        Node root=new Node(preorder[index++]);
        int ed=-1;
        for(int i=start;i<=end;i++){
            if(inorder[i]==root.data){
               ed=i;
                 break;
            }
        }
        root.left=BTconstruction(inorder,preorder,start,ed-1);
        root.right=BTconstruction(inorder,preorder,ed+1,end);
        return root;
    }
    public static void main(String[] args){
        // int[] inorder=new int[5];
        // int[] preorder=new int[5];
        int[] inorder  = {4, 2, 5, 1, 6, 3, 7};
        int[] preorder = {1, 2, 4, 5, 3, 6, 7};

        int start=0;
        int end=6;
      System.out.println(BTconstruction(inorder,preorder,start,end).data)  ;
    }
}