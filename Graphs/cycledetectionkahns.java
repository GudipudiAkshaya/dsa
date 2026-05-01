import java.util.*;
class cycledetectionkahns{
    static void cycledetection(List<List<Integer>> adj, int[] indeg,int n){
           int count=0;
           Queue <Integer> q=new LinkedList<>();
           for(int i=0;i<n;i++){
                  if(indeg[i]==0){
                       q.add(i);
                      
                  }
           }
           while(!q.isEmpty()){
                  int ele=q.poll();
                    count++;
                  for(int v:adj.get(ele)){
                     indeg[v]--;
                       if(indeg[v]==0){
                           q.add(v);
                         
                       }
                  }
           }
           if(count!=n){
               System.out.println("cycle detected");
           }
           else{
                System.out.println("no cycle detected");
           }

    }
    public static void main(String[] args){
        int n=5;
        int [] indeg=new int[n];
          List<List<Integer>> adj=new ArrayList<>();
          for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
          }
          adj.get(0).add(1);
          adj.get(4).add(1);
          adj.get(1).add(2);
          adj.get(2).add(3);
          adj.get(3).add(1);
          for(int i=0;i<n;i++){
               for(int v:adj.get(i)){
                 indeg[v]++;
               }
          }
          cycledetection(adj,indeg,n);
    }
}