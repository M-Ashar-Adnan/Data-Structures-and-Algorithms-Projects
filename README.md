# Data Structures & Algorithms Projects

A consolidated portfolio of Java-based implementations of core data structures and algorithms. These projects move beyond abstract textbook examples to demonstrate practical, real-world applications of computer science concepts, ranging from geographic network routing to bitwise file compression.

## Featured Projects

### 1. Java Huffman File Compressor
A lossless data compression engine that shrinks standard text files by ~50%.
* **Core Concepts:** Huffman Coding, Priority Queues, Binary Trees, Greedy Algorithms.
* **Technical Highlight:** Utilizes deep bitwise manipulation (`<<`, `|`) to pack variable-length binary codes into physical Java `byte`s, achieving true storage reduction on the disk, complete with a lossless decompression engine.

### 2. OSPF Routing Simulator (Peshawar to Dubai)
A geographic network routing simulator that calculates the absolute fastest path for data packets traveling internationally.
* **Core Concepts:** Dijkstra’s Algorithm, Adjacency Lists, Graph Theory.
* **Technical Highlight:** Replaced standard matrix searches with a Min-Priority Queue to optimize time complexity to $O(E \log V)$. Exports routing telemetry to CSV for external visualization.

### 3. Sorting Algorithms Benchmark
A performance testing suite that evaluates the time complexity of various sorting methods under different data loads.
* **Core Concepts:** Arrays, Iteration, Time Complexity ($O(n^2)$ vs $O(n \log n)$).
* **Technical Highlight:** Measures and compares the exact execution time of algorithms like Bubble Sort, Insertion Sort, and Merge Sort using randomized data arrays.

### 4. Search Algorithms Benchmark
A performance analysis tool comparing the efficiency of linear and logarithmic search algorithms across large datasets.
* **Core Concepts:** Binary Search, Linear Search, Arrays, Time Complexity ($O(n)$ vs $O(\log n)$).
* **Technical Highlight:** Measures real-time execution speeds in nanoseconds to practically demonstrate why Binary Search is exponentially faster than Linear Search on massive, sorted datasets.

## Technology Stack
* **Language:** Java
* **Concepts:** Advanced Data Structures, Algorithm Design, File I/O, Bitwise Operations, Graph Traversal.
* **Tools:** Git, GitHub, IntelliJ IDEA / Eclipse.
