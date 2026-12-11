import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class BFSTraversal {
    public static ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj){
        ArrayList<Integer> bfs = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        boolean visit[] = new boolean[adj.size()];
        q.add(0);
        visit[0] = true;
        while(!q.isEmpty()){
            int node = q.poll();
            bfs.add(node);
            for(int it:adj.get(node)){
                if(visit[it] == false){
                    visit[it] = true;
                    q.add(it);
                }
            }
        }
        return bfs;
    }

    public static void main(String[] args) {
            int V = 5;
            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
            adj.get(0).add(1);
            adj.get(0).add(2);
            adj.get(1).add(3);
            adj.get(1).add(4);
            ArrayList<Integer> result = bfs(adj);
            System.out.println("BFS Traversal: " + result);
    }
}
