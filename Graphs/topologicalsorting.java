import java.util.*;
class topologicalsorting{
    static void topologicalsorting(List<List<Integer>> adj,boolean [] visited,int j, Stack<Integer> s){
        visited[j]=true;
        for(int i :adj.get(j)){
             if(!visited[i]){
                
                  topologicalsorting(adj,visited,i,s);
             }
        }

        s.push(j);     
    }
    public static void main(String[] args){
        boolean[] visited=new boolean[5];
        Stack <Integer> s=new Stack<>();
         List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<5;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(1).add(3);
        adj.get(3).add(4);
        adj.get(2).add(3);
        adj.get(2).add(4);
        for(int i=0;i<5;i++){
              if(!visited[i]){
                   topologicalsorting(adj,visited,i,s);
              }
        }
         int[] result = new int[5];
        int index = 0;
        while (!s.isEmpty()) {
            result[index++] = s.pop();
        }
        for(int i=0;i<5;i++){
            System.out.println(result[i]);
        }
    }

}