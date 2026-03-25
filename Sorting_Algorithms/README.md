# Advanced Sorting Benchmark: Beyond Big-O 

As a Computer Science student, I wanted to go beyond textbook theory and see exactly what happens inside sorting algorithms when they run on a modern machine (an M1 Mac). Instead of just tracking time, this project instruments the Java code to track the actual internal mechanics: **Comparisons, Swaps, and Memory Usage**.

We put five classic algorithms to the test with data sizes ranging from 1,000 to 50,000 elements.

## 📊 The Four Big Discoveries

### 1. The Speed Gap (Time Complexity)
![Time Graph](sorting_01_time.png)
The difference between the `O(n^2)` algorithms (Bubble, Selection, Insertion) and the `O(n log n)` algorithms (Merge, Quick) is massive. Bubble Sort struggles significantly as the array grows, while Quick Sort and Merge Sort stay nearly flat, proving why they are the industry standards for large datasets. Quick Sort took the crown as the fastest overall.

### 2. The Logic Cost (Comparisons)
![Comparisons Graph](sorting_02_comparisons.png)
This graph tracks how many times the code has to ask, "Is element A bigger than element B?"
Interestingly, Bubble Sort and Selection Sort make the exact same, highest number of comparisons (their lines overlap perfectly). Merge Sort and Quick Sort are incredibly efficient, asking far fewer questions to organize the same amount of data.

### 3. The Movement Cost (Swaps & Writes)
![Swaps Graph](sorting_03_swaps.png)
**This is the most surprising insight of the project!** Even though Selection Sort takes a long time and makes millions of comparisons, it makes almost *zero* swaps compared to the others. It only swaps once per pass. Meanwhile, Bubble Sort and Insertion Sort are constantly shifting data around. If writing data to memory was a highly expensive operation, Selection Sort would easily beat the other `O(n^2)` algorithms.

### 4. The Space Trade-off (Memory Usage)
![Memory Graph](sorting_04_memory.png)
Why not always use Merge Sort if it's so fast? This graph answers that question. Merge Sort achieves its speed by creating new sub-arrays, consuming a massive amount of auxiliary memory (scaling up rapidly in kilobytes). Meanwhile, Quick Sort, Bubble, Selection, and Insertion Sort do all their work "in-place," using almost zero extra RAM.

## 🛠️ How to Run
1. Clone this repository and open it in your Java IDE.
2. Run `Main.java` to execute the benchmarks and generate `advanced_benchmarks.csv`.
3. Open the provided `.m` script in MATLAB to render the four analytical graphs.