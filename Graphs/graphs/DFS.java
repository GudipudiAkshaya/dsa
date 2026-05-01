import java.util.*;

class DFSExample {
    static void dfs(int node, boolean[] visited, ArrayList<ArrayList<Integer>> adj) {
        // Mark current node as visited
        visited[node] = true;
        System.out.print(node + " ");

        // Visit all unvisited neighbors
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, adj);
            }
        }
    }

    public static void main(String[] args) {
        int V = 5; // number of vertices

        // Create adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Add edges
        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(3);
        adj.get(1).add(4);

        boolean[] visited = new boolean[V];

        System.out.println("DFS Traversal:");
        dfs(0, visited, adj); // start DFS from node 0
    }
}
