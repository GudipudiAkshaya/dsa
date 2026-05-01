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
class Deserialization{
    static int empty=-1;
    static int index=0;
    static Node deserial(int[] arr){
       if(arr.length==index)
           return null;
        int val=arr[index];
        if(val==empty){
            return null;
        }
        index++;
        Node root=new Node(val);
        root.left=deserial(arr);
        root.right=deserial(arr);
        return root;
    }
    public static void main(String[] args) {
           int[] arr={10,20,-1,-1,-1};
           System.out.println(deserial(arr).data);
    }
}