import java.util.*;
class shortestpathDAG{
    static class Edge{
           int a,b;
             Edge(int v,int w){
               a=v;
               b=w;
           }
    }
    static void shortestpath(List<List<Edge>> adj,Stack<Integer> stack,int V){
       boolean[] visited=new boolean[V];
       for(int i=0;i<V;i++){
             if (!visited[i]){
                topologicalsorting(adj,stack,V,i,visited);
             }
       }
       int [] dist=new int[V];
       Arrays.fill(dist,Integer.MAX_VALUE);
       dist[0]=0;

       while(!stack.isEmpty()){
           int u=stack.pop();
             for(Edge e:adj.get(u)){
                    if(dist[e.a]>dist[u]+e.b){
                           dist[e.a]=dist[u]+e.b;
                    }
             }
       }
       for (int i = 0; i < V; i++) {
            if (dist[i] == Integer.MAX_VALUE)
                System.out.println(i + " : INF");
            else
                System.out.println(i + " : " + dist[i]);
        }
    }
    static void topologicalsorting(List<List<Edge>> adj,Stack <Integer> stack,int V,int i,boolean[] visited){
           visited[i]=true;
           for(Edge e:adj.get(i)){
                 if(!visited[e.a]){
                       topologicalsorting(adj,stack,V,e.a,visited);
                 }
           }
           stack.push(i);
    }
     public static void main(String[] args){ 
           Scanner sc=new Scanner(System.in);
           int V=sc.nextInt();
           int E=sc.nextInt();
           Stack<Integer> stack=new Stack<>();
           List<List<Edge>> adj=new ArrayList<>();
           for(int i=0;i<V;i++){
               adj.add(new ArrayList<>());
           }
           for(int i=0;i<E;i++){
               int u=sc.nextInt();
               int v=sc.nextInt();
               int w=sc.nextInt();
               adj.get(u).add(new Edge(v,w));
           } 
           shortestpath(adj,stack,V);
     }
}