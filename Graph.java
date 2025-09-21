package StudyOpedia;
import java.util.*;

class Graph {
    private int V;
    private int[][] adjMatrix;

//    public void createGraph(int vertices) {
//        this.V = vertices;
//        adjMatrix = new int[V][V];
//        for (int[] row : adjMatrix)
//            Arrays.fill(row, Integer.MAX_VALUE);
//    }
//
//    public void addEdge(int u, int v, int weight) {
//        adjMatrix[u][v] = weight;
//        adjMatrix[v][u] = weight; // Undirected graph
//    }
//
//    public void findShortestPath(int start, int target) {
//        int[] dist = new int[V];
//        int[] parent = new int[V];
//        boolean[] visited = new boolean[V];
//        Arrays.fill(dist, Integer.MAX_VALUE);
//        Arrays.fill(parent, -1);
//        dist[start] = 0;
//
//        for (int i = 0; i < V; i++) {
//            int u = minDistance(dist, visited);
//            if (u == -1) break;
//            visited[u] = true;
//
//            for (int v = 0; v < V; v++) {
//                if (!visited[v] && adjMatrix[u][v] != Integer.MAX_VALUE &&
//                        dist[u] + adjMatrix[u][v] < dist[v]) {
//                    dist[v] = dist[u] + adjMatrix[u][v];
//                    parent[v] = u;
//                }
//            }
//        }
//
//        System.out.print("Shortest Path: ");
//        printPath(parent, target);
//        System.out.println("\nTotal Weight: " + dist[target]);
//    }
//
//    private int minDistance(int[] dist, boolean[] visited) {
//        int minIndex = -1, minValue = Integer.MAX_VALUE;
//        for (int v = 0; v < V; v++) {
//            if (!visited[v] && dist[v] < minValue) {
//                minValue = dist[v];
//                minIndex = v;
//            }
//        }
//        return minIndex;
//    }
//
//    private void printPath(int[] parent, int v) {
//        if (parent[v] == -1) {
//            System.out.print(v);
//            return;
//        }
//        printPath(parent, parent[v]);
//        System.out.print(" -> " + v);
//    }
//
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        Graph g = new Graph();
//
//        System.out.print("Enter number of vertices: ");
//        int vertices = sc.nextInt();
//        g.createGraph(vertices);
//
//        System.out.print("Enter number of edges: ");
//        int edges = sc.nextInt();
//
//        System.out.println("Enter edges (format: u v weight): ");
//        for (int i = 0; i < edges; i++) {
//            int u = sc.nextInt();
//            int v = sc.nextInt();
//            int weight = sc.nextInt();
//            g.addEdge(u, v, weight);
//        }
//
//        System.out.print("Enter source vertex: ");
//        int source = sc.nextInt();
//
//        System.out.print("Enter target vertex: ");
//        int target = sc.nextInt();
//
//        g.findShortestPath(source, target);
//        sc.close();

    }
}
