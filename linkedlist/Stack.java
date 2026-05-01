class Stack{
  
   static int top=-1;
    static void push(int[] stack,int data){
         if (top == stack.length - 1){
            System.out.println("stack is full");
         }
         else{
                  stack[top++]=data;
         }
    }
    static void pop(int[] stack){
        if(top==-1){
            System.out.println("you can pop items");
        }
        else{
            top--;
            System.out.println(stack[top]);
        }
    }
    static void peek(int[] stack){
           if(top==-1){
            System.out.println("there is no peek");
           }
           else{
             System.out.println(stack[top]);
           }
    }
    public static void main(String[] args) {
          int[] stack=new int[5];
            push(stack,10);
            pop(stack);
            peek(stack);
    }
}