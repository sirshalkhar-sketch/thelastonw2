import java.util.*;

public class BreadthFirstSearch<V> implements Search<V> {

    @Override
    public List<Vertex<V>> search(Vertex<V> start) {

        List<Vertex<V>> visited = new ArrayList<>();

        Queue<Vertex<V>> queue = new LinkedList<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {

            Vertex<V> current = queue.poll();

            for (Vertex<V> neighbor :
                    current.getAdjacentVertices().keySet()) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);

                    queue.add(neighbor);
                }
            }
        }

        return visited;
    }
}