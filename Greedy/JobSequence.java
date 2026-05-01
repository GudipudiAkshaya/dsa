import java.util.Arrays;
class Job{
      int id,deadline,profit;
      Job(int id,int deadline,int profit){
         this.id=id;
         this.deadline=deadline;
         this.profit=profit;
      }
}

class JobSequence{
    public static void main(String[] args) {
        Job arr[]={new Job(0,4,70),new Job(1,1,80),new Job(2,1,30),new Job(3,1,100)};
        Arrays.sort(arr,(a,b)->b.profit-a.profit);
        int maxdeadline=0;
        for(int i=0;i<arr.length;i++){
             maxdeadline=Math.max(maxdeadline,arr[i].deadline);
        }
        int[] slot=new int[maxdeadline+1];
        Arrays.fill(slot,-1);
        int totalProfit = 0;
        int count = 0;
        for(int i=0;i<arr.length;i++){
            for(int j=arr[i].deadline;j>0;j--){
                if(slot[j]==-1){
                    slot[j]=arr[i].id;
                     totalProfit += arr[i].profit;
                    count++;
                    break;
                }
            }
        }
        System.out.println("Number of jobs done: " + count);
        System.out.println("Total Profit: " + totalProfit);
    }}
