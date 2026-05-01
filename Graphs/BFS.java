import java.util.*;
class BFS{
   static void bfs(List<List<Integer>> adj,boolean[] visited,int source){
        Queue <Integer> q=new LinkedList<>();
        visited[source]=true;
        q.add(source);
        while(!q.isEmpty()){
            int item=q.poll();
              System.out.println(item);
            for(int v:adj.get(item)){
                if(!visited[v]){
                    q.add(v);
                    visited[v]=true;
                }
            }
        }
     
    }
     public static void main(String[] args){
        boolean []visited=new boolean[5];
        int source=0;
       List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<5;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(0).add(2);
        adj.get(2).add(0);
        adj.get(2).add(3);
        adj.get(3).add(2);
        adj.get(3).add(1);
        adj.get(1).add(3);
        adj.get(1).add(4);
        adj.get(4).add(1);
        adj.get(3).add(4);
        adj.get(4).add(3);
        for(int i=0;i<5;i++){
            if(!visited[i]){
                bfs(adj,visited,source);
            }
        }
     }
}