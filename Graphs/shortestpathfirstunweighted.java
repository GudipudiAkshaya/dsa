import java.util.*;
class shortestpathfirstunweighted{
     static void  bfs(List<List<Integer>>adj,int source,int V){
        boolean []visited=new boolean[V];
        int []dist=new int[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
         dist[source]=0;
         visited[source]=true;
         Queue <Integer> q=new LinkedList<>();
         q.add(source);
         while(!q.isEmpty()){
            int u=q.poll();
           
                   for(int v:adj.get(u)){
                     if(visited[v]== false){
                        visited[v]=true;
                        dist[v]=dist[u]+1;
                        q.add(v);
                    }
                    }
           
         }
         System.out.println("distance");
         for(int i=0;i<V;i++){
            System.out.println(dist[i]);
         }
        
    }
public static void main(String[] args){
    int V=4;
    List<List<Integer>> adj=new ArrayList<>();
    for(int i=0;i<V;i++){
        adj.add(new ArrayList<>());
    }
    adj.get(0).add(1);
    adj.get(1).add(0);
    adj.get(1).add(2);
    adj.get(2).add(1);
    adj.get(0).add(2);
    adj.get(2).add(0);
    adj.get(2).add(3);
    adj.get(3).add(2);
    int source=0;
    bfs(adj,source,V);
}
}