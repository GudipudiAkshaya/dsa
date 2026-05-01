import java.util.*;
class kosaraju{
      int V;
      List<List<Integer>> adj=new ArrayList<>();
       kosaraju(int v){
        V=v;
         for(int i=0;i<V;i++){
        adj.add(new ArrayList<>());
            
      }
    }

     void addEdge(int u,int v){
          adj.get(u).get(v);
     }
     
     void fillOrder(int i,boolean[] visited,Stack<Integer> stack){
        visited[i]=true;
        for(int v:adj.get(i)){
            if(!visited[v]){
                fillOrder(v,visited,stack)
            }
        }
        stack.push(i);
     }
    void printSCC(){
         Stack <Integer> stack=new Stack<>();
         Boolean[] visited=new Boolean[V];

         for(int i=0;i<V;i++){
            if(!visited[i]){
                fillOrder(i,visited,stack);
            }
         }
    }
     
}
class kosarajusalgorithm{
    public static void main(String[] args){
          kosaraju g=new kosaraju(5);
          g.addEdge(0,1);
          g.addEdge(1,2);
          g.addEdge(2,3);
          g.addEdge(3,0);
          g.addEdge(3,4);
          g.addEdge(4,5);
          g.addEdge(5,4);

          System.out.println("Strongly connected");
          g.printSCC()
    }
}