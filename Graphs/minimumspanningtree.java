import java.util.*;
class MST{
         int primsMST(int graph[][]){
            int res=0;
            int V=graph.length;
            int[] key=new int[V];
            boolean[] mst=new boolean[V];
           
            Arrays.fill(key,Integer.MAX_VALUE);
             key[0]=0;
            for(int count=0;count<V;count++){
                int u=-1;
                for(int i=0;i<V;i++){
                     if(!mst[i] && (u==-1||key[i]<key[u])){
                          u=i;
                     }
                }
                mst[u]=true;
                res=res+key[u];
                for(int v=0;v<V;v++){
                      if(!mst[v]&&graph[u][v]!=0&& graph[u][v]<key[v]){
                           key[v]=graph[u][v];
                      }
                }
            }
            return res;

         }   
    }
class minimumspanningtree{
    public static void main(String[] args){
        MST t=new MST();
        int graph[][]=new int[][]{{0,1,2,0},{0,0,2,3},{0,1,0,3},{0,1,2,0}};
        int res= t.primsMST(graph);
        System.out.println(res);
    }
}