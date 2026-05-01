import java.util.*;
import java.lang.*;
class Dijkstras{
      public static int [] dijkstra(int [][]graph){
        int V=graph.length;
        int []dist=new int[V];
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[0]=0;
        boolean[] visited=new boolean[V];
        for(int count=0;count<V;count++){
              int u=-1;
              for(int i=0;i<V;i++){
                 if(!visited[i]&&(u==-1||dist[i]<dist[u])){
                    u=i;
                 }
              }
              visited[u]=true;
              for(int v=0;v<V;v++){
                   if(!visited[v]&&graph[u][v]!=0){
                        if(dist[v]>dist[u]+graph[u][v]){
                            dist[v]=dist[u]+graph[u][v];
                        }
                   }
              }
        }
        return dist;
      }
    public static void main(String[] args){
           int[][] graph=new int[][]{{0,50,100,0},{50,0,30,200},{100,30,0,20},{0,200,20,0}};
           int[]d=dijkstra(graph);
           for(int i=0;i<d.length;i++){
                System.out.println(d[i]);
           }
    }
}