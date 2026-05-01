import java.util.*;
class detectcycleundirected{
          
    public static void main(String[] args){
        int V=6;
        boolean [] visited=new boolean[V];
         
         int source=0;
         List<List<Integer>> adj=new ArrayList<>();
         for(int i=0;i<V;i++){
              adj.add(new ArrayList<>());
         }
         addEdge(adj,0,1);
         addEdge(adj,1,2);
         addEdge(adj,2,3);
         addEdge(adj,0,1);
         addEdge(adj,1,4);
         addEdge(adj,4,5);
         System.out.println(cycledetect(adj,source,-1,visited));
        
    }
   static boolean cycledetect(List<List<Integer>> adj,int i,int parent,boolean[] visited){
        
        
        visited[i]=true;
        for(int v:adj.get(i)){
            if(!visited[v]){
               if( cycledetect(adj,v,i,visited)){
                     return true;
               }
            }
             else if(v!=parent){
                  return true;
             }
        }
        return false;

    }
   static void addEdge(List<List<Integer>> adj,int u,int v){
        adj.get(u).add(v);
        adj.get(v).add(u);
    }
}