// class Coins{
//     public static void main(String[] args) {
//          int[] coins={10,5,2,1};
//          int sum=15;
//          int count=0;
//          for(int i=0;i<coins.length;i++){
//               while(sum>=coins[i]){
//                    sum-=coins[i];
//                    count++;
//               }
//               if(sum==0){
//                 break;
//               }
//          } 
//          System.out.println(count);
//     }}

class Coins{
    public static void main(String[] args) {
         int[] coins={10,5,2,1};
         int sum=15;
         int count=0;
         for(int i=0;i<coins.length;i++){
              if(sum>=coins[i]){
               
                int temp=sum/coins[i];
                 sum -= temp * coins[i];
                count=count+temp;
              }
              if(sum==0){
                break;
              }
         } 
         System.out.println(count);
    }}

