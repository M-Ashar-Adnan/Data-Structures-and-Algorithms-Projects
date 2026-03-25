package models;

public class Link {
    public Router target;
    public double cost;
    public boolean isShortestPath = false;

    public Link(Router target, double cost) {
        this.target = target;
        this.cost = cost;
    }
}