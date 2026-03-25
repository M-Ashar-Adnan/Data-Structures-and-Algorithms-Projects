package runner;

import models.Router;
import engine.DijkstraEngine;
import utils.Exporter;

public class Main {
    public static void main(String[] args) {
        DijkstraEngine network = new DijkstraEngine();

        // Creating nodes with geographical coordiates ( Longitude, Latitude)
        Router peshawar = new Router(1, "Home-Peshawar", 71.5, 34.0);
        Router islamabad = new Router(2, "ISP-Core-Islamabad", 73.0, 33.7);
        Router lahore = new Router(3, "Core-Lahore", 74.3, 31.5);
        Router quetta = new Router(4, "Western-Hub-Quetta", 67.0, 30.2);
        Router karachi = new Router(5, "Submarine-Cable-Karachi", 67.0, 24.8);
        Router gwadar = new Router(6, "Backup-Landing-Gwadar", 62.3, 25.1);
        Router muscat = new Router(7, "Oman-Exchange-Muscat", 58.4, 23.6);
        Router fujairah = new Router(8, "UAE-Landing-Fujairah", 56.3, 25.1);
        Router dubai = new Router(9, "Destination-Dubai", 55.3, 25.2);

        network.addRouter(peshawar); network.addRouter(islamabad);
        network.addRouter(lahore); network.addRouter(quetta);
        network.addRouter(karachi); network.addRouter(gwadar);
        network.addRouter(muscat); network.addRouter(fujairah);
        network.addRouter(dubai);

        // Adding Links (Cost = Network Latency in milliseconds)
        network.addLink(peshawar, islamabad, 5);  // Fast fiber
        network.addLink(peshawar, quetta, 25);    // Slower overland route
        network.addLink(islamabad, lahore, 8);
        network.addLink(islamabad, karachi, 30);  // Long haul fiber
        network.addLink(lahore, karachi, 28);
        network.addLink(quetta, karachi, 15);
        network.addLink(quetta, gwadar, 20);
        network.addLink(karachi, gwadar, 10);

        // Submarine Cables data
        network.addLink(karachi, muscat, 40);     // SEA-ME-WE Cable
        network.addLink(karachi, fujairah, 45);   // Direct UAE Cable
        network.addLink(gwadar, muscat, 25);      // Shorter submarine hop

        // Middle East Terrestrial data
        network.addLink(muscat, fujairah, 12);
        network.addLink(muscat, dubai, 20);
        network.addLink(fujairah, dubai, 5);      // High speed local UAE link

        // Shortest distance from Peshawar to Dubai using Dijkstra Algorithm.
        network.calculateShortestPath(peshawar);
        network.markShortestPath(dubai);

        //Exporting
        Exporter.exportToCSV(network);
    }
}