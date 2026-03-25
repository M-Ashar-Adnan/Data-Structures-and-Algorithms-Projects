# 🌍 International Network Routing Simulator: Peshawar to Dubai

Hi! I'm a Computer Science student, and this project takes Dijkstra's Algorithm out of the textbook and applies it to real-world internet infrastructure.

Instead of finding the shortest path between abstract "Node A" and "Node B," this project simulates the OSPF (Open Shortest Path First) routing protocol to find the fastest path for a data packet traveling from my home in Peshawar, Pakistan, to a destination server in Dubai, UAE.

## 🛠️ The Tech Stack
* **Algorithm Engine:** Java (Priority Queue implementation of Dijkstra's Algorithm, `O(E log V)`)
* **Data Export:** Java File I/O (Generates `routers.csv` and `links.csv`)
* **Visualization:** MATLAB (Cyber-dark mode geographic topology mapping)

## 🗺️ The Network Topology
I mapped out a rough geographic network using Longitude and Latitude coordinates. The network includes:
* **Local ISPs & Core Routers:** Peshawar, Islamabad, Lahore, Quetta.
* **Submarine Cable Landings:** Karachi and Gwadar.
* **Middle East Exchanges:** Muscat (Oman), Fujairah (UAE), and Dubai (UAE).

The **"Cost"** (Edge Weight) between these nodes represents **Network Latency** measured in milliseconds (ms). Fast fiber optic links have lower costs, while longer overland or submarine routes have higher costs.

## 📊 The Results & Visualization
When the Java engine finishes calculating the shortest path, MATLAB renders the results into the visual dashboard below.

![International Routing Map](international_routing_map.png)

**How to read the map:**
* 🟡 **Yellow Node:** The source (Home-Peshawar).
* 🔴 **Red Node:** The destination (Destination-Dubai).
* 🔵 **Blue Nodes:** Intermediate routers and submarine cable landing stations.
* 🌫️ **Grey Lines:** The alternative physical routes the packet *could* have taken.
* 🟢 **Glowing Green Line:** The mathematically proven fastest route.

**The Winning Route:**
The algorithm successfully bypassed slower regional routes to find the absolute fastest path:
1. **Peshawar** to **Islamabad** (5 ms)
2. **Islamabad** down the long-haul fiber to **Karachi** (30 ms)
3. **Karachi** via submarine cable to **Fujairah** (45 ms)
4. **Fujairah** to **Dubai** (5 ms)
* **Total Latency:** 85 milliseconds.

## 🚀 How to Run This Project
1. Open the project in your Java IDE.
2. Run `Main.java` to execute the OSPF simulation. This will automatically generate `routers.csv` and `links.csv` in your project folder.
3. Open MATLAB (or MATLAB Online) and ensure the two CSV files are in your directory.
4. Run the provided `.m` script to render the geographic map and trace the shortest path.