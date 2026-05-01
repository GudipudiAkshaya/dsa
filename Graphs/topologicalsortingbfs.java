import java.util.*;
class topologicalsortingbfs{
     static void topodfs( List<List<Integer>> adj,boolean[] visited,int[] indeg){
        Queue<Integer> q=new LinkedList<>();
           for(int i=0;i<5;i++){
              if(indeg[i]==0){
                     q.add(i);
                     
               }
           }
           while(!q.isEmpty()){
                int ele=q.poll();
                 System.out.println(ele);
                for(int v:adj.get(ele)){
                    indeg[v]--;
                    if(indeg[v]==0){
                        q.add(v);
                         
                    }
                }
           }
     }
    public static void main(String[] args){
     boolean[] visited=new boolean[5];
         int []indeg=new int[5];
         List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<5;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(2);
        adj.get(0).add(3);
        adj.get(2).add(3);
        adj.get(1).add(3);
        adj.get(1).add(4);
        for(int i=0;i<5;i++){
            for(int v:adj.get(i)){
                 indeg[v]++;
            }
        }
        topodfs(adj,visited,indeg);
}
}