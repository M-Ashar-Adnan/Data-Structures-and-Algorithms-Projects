package utils;

import engine.DijkstraEngine;
import models.Router;
import models.Link;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Set;

public class Exporter {
    public static void exportToCSV(DijkstraEngine network) {
        try {
            // Exporting Router Info
            PrintWriter routerWriter = new PrintWriter(new FileWriter("routers.csv"));
            routerWriter.println("ID,Name,X,Y");
            for (Router r : network.routers) {
                routerWriter.println(r.id + "," + r.name + "," + r.x + "," + r.y);
            }
            routerWriter.close();

            // Exporting Links Info
            PrintWriter linkWriter = new PrintWriter(new FileWriter("links.csv"));
            linkWriter.println("SourceID,TargetID,Cost,IsPath");

            Set<String> processedLinks = new HashSet<>();

            for (Router source : network.routers) {
                for (Link link : network.adjacencyList.get(source)) {
                    String linkId1 = source.id + "-" + link.target.id;
                    String linkId2 = link.target.id + "-" + source.id;

                    if (!processedLinks.contains(linkId1) && !processedLinks.contains(linkId2)) {
                        int isPath = link.isShortestPath ? 1 : 0;
                        linkWriter.println(source.id + "," + link.target.id + "," + link.cost + "," + isPath);
                        processedLinks.add(linkId1);
                    }
                }
            }
            linkWriter.close();
            System.out.println("Topology exported successfully for MATLAB.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}