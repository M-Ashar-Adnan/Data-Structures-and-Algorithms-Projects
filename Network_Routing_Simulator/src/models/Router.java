package models;

public class Router {
    public int id;
    public String name;
    public double x;
    public double y;
    public double minCost = Double.POSITIVE_INFINITY;
    public Router previous;

    public Router(int id, String name, double x, double y) {
        this.id = id;
        this.name = name;
        this.x = x;
        this.y = y;
    }
}