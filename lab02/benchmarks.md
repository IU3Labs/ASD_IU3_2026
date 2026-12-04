
# Lab 2 — Benchmark Results

## 1. Min-Heap vs Max-Heap (Task 1B)

The benchmark was performed using 100,000 randomly generated integers.

| Data Structure | Number of Elements | Execution Time |
|---|---:|---:|
| Min-Heap | 100,000 | 28.0797 ms |
| Max-Heap | 100,000 | 32.9273 ms |

### Conclusion

Both Min-Heap and Max-Heap have the same asymptotic complexity.

- Insertion: O(log n)
- Extraction: O(log n)
- Peek: O(1)

In this experiment, Min-Heap was slightly faster than Max-Heap.

The difference was approximately 4.85 ms. This result may depend on JVM optimization, hardware, and execution conditions. Therefore, one measurement does not prove that Min-Heap is always faster.

## 2. Implementation Summary

The custom priority queue uses a dynamic array to store heap elements.

The implementation supports:

- Min-Heap using natural ordering.
- Max-Heap using a reverse comparator.
- Automatic array resizing.
- Insertion and extraction.
- Removing a specific element.
- Accessing the highest-priority element.

The TopK algorithm uses the custom priority queue to find the k smallest elements.

Its time complexity is O(n log k), where n is the input size and k is the requested number of elements.
