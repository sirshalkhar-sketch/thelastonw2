import java.util.*;

public class DijkstraSearch<V> {

    private Map<Vertex<V>, Double> distances;
    private Map<Vertex<V>, Vertex<V>> previous;

    public DijkstraSearch() {

        distances = new HashMap<>();
        previous = new HashMap<>();
    }

    public void dijkstra(Vertex<V> start) {

        PriorityQueue<Vertex<V>> queue =
                new PriorityQueue<>(
                        Comparator.comparingDouble(distances::get)
                );

        distances.put(start, 0.0);

        queue.add(start);

        while (!queue.isEmpty()) {

            Vertex<V> current = queue.poll();

            for (Map.Entry<Vertex<V>, Double> entry :
                    current.getAdjacentVertices().entrySet()) {

                Vertex<V> neighbor = entry.getKey();

                double weight = entry.getValue();

                double newDistance =
                        distances.get(current) + weight;

                if (!distances.containsKey(neighbor)
                        || newDistance < distances.get(neighbor)) {

                    distances.put(neighbor, newDistance);

                    previous.put(neighbor, current);

                    queue.add(neighbor);
                }
            }
        }
    }

    public double getDistance(Vertex<V> vertex) {
        return distances.getOrDefault(vertex, Double.MAX_VALUE);
    }

    public List<Vertex<V>> getPath(Vertex<V> target) {

        List<Vertex<V>> path = new ArrayList<>();

        Vertex<V> current = target;

        while (current != null) {

            path.add(current);

            current = previous.get(current);
        }

        Collections.reverse(path);

        return path;
    }
}