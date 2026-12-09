import java.util.*;
class IntroductiontoGraph {
    public static void main(String[] args) {

        //Adjancy Matrix
        /*int V = 4;
        int[][] graph = new int[V][V];


        graph[0][1] = 1;
        graph[0][2] = 1;
        graph[1][2] = 1;
        graph[1][3] = 1;

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                System.out.print(graph[i][j] + " ");
            }
            System.out.println();
        }*/

        //Adjency List
        /*int V = 4;

        ArrayList<ArrayList<Integer>> graph =
                new ArrayList<>();

        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }
        graph.get(0).add(1);
        graph.get(0).add(2);

        graph.get(1).add(0);
        graph.get(1).add(2);
        graph.get(1).add(3);

        graph.get(2).add(0);
        graph.get(2).add(1);

        graph.get(3).add(1);
        for (int i = 0; i < V; i++) {
            System.out.println(i + " -> " + graph.get(i));
        }*/
        //Weighted Graph
        int V = 4;

        ArrayList<ArrayList<int[]>> graph =
                new ArrayList<>();

        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        // Adding weighted edges
        addEdge(graph, 0, 1, 10);
        addEdge(graph, 0, 2, 20);
        addEdge(graph, 1, 3, 30);
        addEdge(graph, 2, 3, 40);

        // Display graph
        for (int i = 0; i < V; i++) {
            System.out.print(i + " -> ");

            for (int[] edge : graph.get(i)) {
                System.out.print(
                        "(" + edge[0] + ", " + edge[1] + ") "
                );
            }

            System.out.println();
        }
    }

    static void addEdge(
            ArrayList<ArrayList<int[]>> graph,
            int u, int v, int weight) {

        graph.get(u).add(new int[]{v, weight});
        graph.get(v).add(new int[]{u, weight});
    }

}

