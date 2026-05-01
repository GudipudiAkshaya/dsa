class Node{
      int data;
      Node next;
    Node(int data){
         this.data=data;
         this.next=null;
    }
}

class LinkedListQueue{
   static Node front=null;
    static Node rare=null;
    static void enqueue(int data){
        Node newNode=new Node(data);
        Node temp=front;
        if(rare==null){
            rare=front=newNode;
        }
        rare.next=newNode;
        rare=newNode;
    }
    static void dequeue(){
           if(front==null){
            System.out.println("THere is no element to dequeue");
           }
           else{
             front=front.next;
             if(front==null){
                rare=null;
             }
           }
    }
    static void peek(){
        if(front==null){
            System.out.println("there is no element");
        }
        else{
            System.out.println(front.data);
        }
    }
    public static void main(String[] args) {
         enqueue(2); 
         dequeue(); 
         peek();   
    }
}