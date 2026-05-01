import java.util.*;
class DFS{
     static void dfs(List<List<Integer>> adj,boolean[] visited,int s){
         visited[s]=true;
         System.out.println(s);
         for(int i:adj.get(s)){
            if(!visited[i]){
                  dfs(adj,visited,i);
            }
         }
     }
public static void main(String[] args){
       boolean []visited=new boolean[5];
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
            if (!visited[i]){
                dfs(adj,visited,i);
            }
        }

}
}