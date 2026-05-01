class Queue{
    static int front=-1;
    static int rare=0;
   static  void enqueue(int[] q,int data){
        if(rare==q.length-1){
            System.out.println("queue is full");
        }
        else{
         front=0;
         q[rare]=data;
         rare++;
        }
    }
    static  void dequeue(int[] queue){
            if(front==-1){
                System.out.println("no element is present to dequeue");
            }
            else{
                System.out.println("dequeued element is "+queue[rare]);
                rare--;
            }
    }
    static void peek(int[] queue){
        if(front==-1){
            System.out.println("there is no peek");
        }
        else{
            System.out.println("the peek element is "+queue[rare]);
        }
    }
    public static void main(String[] args) {
        int[] queue=new int[5];
          
          enqueue(queue,5);
          dequeue(queue);
          peek(queue);
    }
}