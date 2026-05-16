public class Main {

    public static void main(String[] args) {

        WeightedGraph<String> graph =
                new WeightedGraph<>(false);

        Vertex<String> a = new Vertex<>("A");
        Vertex<String> b = new Vertex<>("B");
        Vertex<String> c = new Vertex<>("C");
        Vertex<String> d = new Vertex<>("D");
        Vertex<String> e = new Vertex<>("E");

        graph.addVertex(a);
        graph.addVertex(b);
        graph.addVertex(c);
        graph.addVertex(d);
        graph.addVertex(e);

        graph.addEdge(a, b, 5);
        graph.addEdge(a, c, 2);
        graph.addEdge(b, d, 1);
        graph.addEdge(c, d, 7);
        graph.addEdge(c, e, 8);
        graph.addEdge(d, e, 3);

        System.out.println("BFS:");

        BreadthFirstSearch<String> bfs =
                new BreadthFirstSearch<>();

        for (Vertex<String> v : bfs.search(a)) {
            System.out.println(v);
        }

        System.out.println("\nDijkstra:");

        DijkstraSearch<String> dijkstra =
                new DijkstraSearch<>();

        dijkstra.dijkstra(a);

        System.out.println(
                "Shortest distance to E: "
                        + dijkstra.getDistance(e)
        );

        System.out.println("Path:");

        for (Vertex<String> v :
                dijkstra.getPath(e)) {

            System.out.print(v + " ");
        }
    }
}
