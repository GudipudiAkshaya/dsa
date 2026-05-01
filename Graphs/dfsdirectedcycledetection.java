import java.util.*;
class dfsdirectedcycledetection{

    static boolean bfscycledetectiondirected(List<List<Integer>> adj,boolean[] visited,boolean[] recstc,int source){
        visited[source]=true;
        recstc[source]=true;
        for(int i:adj.get(source)){
            if(visited[i]==false&&bfscycledetectiondirected(adj,visited,recstc,i)){
                return true;
            }
            else if (recstc[i]) {
                return true;

            }
        }
         recstc[source]=false;
    return false;
    }
   
    public static void main(String[] args){
        boolean[] visited=new boolean[6];
        boolean[] recstc=new boolean[6];
        int source=0;
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<6;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(2).add(1);
        adj.get(2).add(3);
        adj.get(3).add(4);
        adj.get(4).add(5);
        adj.get(5).add(3);
        for(int i=0;i<6;i++){
            if(visited[i]==false){
                if(bfscycledetectiondirected(adj,visited,recstc,i)==true)
                        
                    System.out.println("true");
            }
        }
        
    }
}