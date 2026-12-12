import java.util.*;
class DFSTraversal {

    public static void dfs(int node,
                           ArrayList<ArrayList<Integer>> adj,
                           boolean visit[],
                           ArrayList<Integer> dfs) {

        visit[node] = true;
        dfs.add(node);

        for (int it : adj.get(node)) {
            if (!visit[it]) {
                dfs(it, adj, visit, dfs);
            }
        }
    }

    public ArrayList<Integer> dfsofGraph(int v,
                                         ArrayList<ArrayList<Integer>> adj) {

        boolean visit[] = new boolean[v];

        ArrayList<Integer> dfs = new ArrayList<>();

        dfs(0, adj, visit, dfs);

        return dfs;
    }

    public static void main(String[] args) {

        int v = 5;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(1).add(3);
        adj.get(1).add(4);

        DFSTraversal obj = new DFSTraversal();

        System.out.println(obj.dfsofGraph(v, adj));
    }
}
