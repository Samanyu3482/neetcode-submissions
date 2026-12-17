class Solution {

    private ArrayList<ArrayList<Integer>> createGraph(int[][] edges, int V) {
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for(int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }
        for(int[] edge : edges) {
            int src = edge[0];
            int dest = edge[1];
            graph.get(src).add(dest);
            graph.get(dest).add(src);
        }
        return graph;
    }
    private boolean isCycleUtil(ArrayList<ArrayList<Integer>> graph, int V, int curr, int par, boolean[] vis) {
        vis[curr] = true;

        for(int i = 0; i < graph.get(curr).size(); i++) {
            int neigh = graph.get(curr).get(i);
            if(vis[neigh] && neigh != par) {
                return true;
            } 
            if(!vis[neigh] && isCycleUtil(graph, V, neigh, curr, vis)) {
                return true;
            }
        }
        return false;
    }
    boolean result = false;
    private int isCycle(ArrayList<ArrayList<Integer>> graph, int V) {
        boolean[] vis = new boolean[V];
        int comp = 0;
        for(int i = 0; i < V; i++) {
            if(!vis[i]) {
                comp++;
                if(isCycleUtil(graph, V, i, -1, vis)) {
                    result = true;
                }
            }
        }
        return comp;
    }
    public boolean validTree(int n, int[][] edges) {
        result = false;
        ArrayList<ArrayList<Integer>> graph = createGraph(edges, n);
        int comp = isCycle(graph, n);
        return (result == false && comp == 1);
    }
}
