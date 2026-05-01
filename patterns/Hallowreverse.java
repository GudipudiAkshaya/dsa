class Hallowreverse{

    public static void main(String[] args){
           for(int i=5;i>0;i--){
              for(int j=i;j>0;j--){
                  if(i==5){
                    System.out.print("*"+" ");
                  }
                  else{
                      if((i!=5&&j==1)||i==j){
                         System.out.print("*"+" ");
                      }
                      else{
                         System.out.print(" "+" ");
                      }
                  }
              }
              System.out.println();
           }
    }
}