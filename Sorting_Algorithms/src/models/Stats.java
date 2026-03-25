package models;

public class Stats {
    public String algorithmName;
    public String dataType;
    public int size;
    public long timeNs = 0;
    public long comparisons = 0;
    public long swaps = 0;
    public long memoryUsedBytes = 0;

    public Stats(String name, String dataType, int size) {
        this.algorithmName = name;
        this.dataType = dataType;
        this.size = size;
    }
}