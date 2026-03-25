package engine;

import models.Router;
import models.Link;
import java.util.*;

public class DijkstraEngine {
    public Map<Router, List<Link>> adjacencyList = new HashMap<>();
    public List<Router> routers = new ArrayList<>();

    public void addRouter(Router router) {
        adjacencyList.putIfAbsent(router, new ArrayList<>());
        routers.add(router);
    }

    public void addLink(Router source, Router dest, double cost) {
        // OSPF links are bidirectional
        adjacencyList.get(source).add(new Link(dest, cost));
        adjacencyList.get(dest).add(new Link(source, cost));
    }

    public void calculateShortestPath(Router source) {
        source.minCost = 0;
        PriorityQueue<Router> queue = new PriorityQueue<>(Comparator.comparingDouble(r -> r.minCost));
        queue.add(source);

        while (!queue.isEmpty()) {
            Router current = queue.poll();

            for (Link link : adjacencyList.get(current)) {
                Router neighbor = link.target;
                double newCost = current.minCost + link.cost;

                if (newCost < neighbor.minCost) {
                    queue.remove(neighbor);
                    neighbor.minCost = newCost;
                    neighbor.previous = current;
                    queue.add(neighbor);
                }
            }
        }
    }

    public void markShortestPath(Router target) {
        Router current = target;
        while (current.previous != null) {
            Router prev = current.previous;
            // Find the link between prev and current and mark it
            for (Link link : adjacencyList.get(prev)) {
                if (link.target == current) link.isShortestPath = true;
            }
            for (Link link : adjacencyList.get(current)) {
                if (link.target == prev) link.isShortestPath = true;
            }
            current = prev;
        }
    }
}