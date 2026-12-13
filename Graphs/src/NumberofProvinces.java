class NumberofProvinces{
    private static void dfs(int i,int[][] adj,boolean[] vis){
        vis[i] = true;
        for(int j = 0;j<adj.length;j++){
            if(adj[i][j] == 1 && !vis[j]){
                dfs(j,adj,vis);
            }
        }
    }
    public static int find(int[][] graph){
        int p = 0;
        int n = graph.length;
        boolean[] vis = new boolean[n];
        for(int i = 0;i< graph.length;i++){
            if(!vis[i]){
                p++;
                dfs(i,graph,vis);
            }
        }
        return p;
    }

    public static void main(String[] args) {
        int[][] graph = {
                {1, 1, 0},
                {1, 1, 0},
                {0, 0, 1}
        };

        System.out.println("Number of Provinces: " + find(graph));
    }
}
