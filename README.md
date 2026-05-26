<div align="center">

```
╔══════════════════════════════════════════════════════╗
║     S O R T I N G   &   S E A R C H I N G           ║
║          A L G O R I T H M S   —   J A V A          ║
╚══════════════════════════════════════════════════════╝
```

[![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.java.com)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)](LICENSE)
[![Algorithms](https://img.shields.io/badge/Algorithms-5-brightgreen?style=for-the-badge)](#-algorithms-implemented)
[![Status](https://img.shields.io/badge/Status-Active-success?style=for-the-badge)]()

> A clean, well-documented Java implementation of fundamental sorting and searching algorithms — built for learning, reference, and performance analysis.

</div>

---

## 📌 Table of Contents

- [Overview](#-overview)
- [Algorithms Implemented](#-algorithms-implemented)
- [Complexity Summary](#-complexity-summary)
- [Getting Started](#-getting-started)
- [Usage Example](#-usage-example)
- [Code Structure](#-code-structure)
- [Key Improvements](#-key-improvements)

---

## 🔍 Overview

This project demonstrates **five core algorithms** used in computer science, implemented in pure Java with:

- ✅ Clean, readable code with inline complexity comments
- ✅ Early-exit optimisation in Bubble Sort
- ✅ Overflow-safe midpoint calculation in Binary Search
- ✅ Shared `swap()` utility to eliminate code duplication
- ✅ Interactive CLI for live input and output

---

## ⚙️ Algorithms Implemented

### 1 · Array Comparisons

```
B[] = [3, 7, 1]
A[] = [2, 5, 4]

For B[0]=3 → elements in A that are ≤ 3 → {2} → count = 1
For B[1]=7 → elements in A that are ≤ 7 → {2,5,4} → count = 3
For B[2]=1 → elements in A that are ≤ 1 → {} → count = 0

Output: 1 3 0
```

---

### 2 · Binary Search `O(log n)`

Requires a **sorted** array. Eliminates half the search space each iteration.

```
Array: [1, 3, 5, 7, 9, 11, 13]
Key:   7

Step 1 → mid = 3 → arr[3] = 7 ✔ FOUND at index 3
```

```
Step-by-step for key = 11:

[1, 3, 5, 7, 9, 11, 13]
 ↑           ↑        ↑
low         mid      high

mid=9 < 11 → move low right

         [9, 11, 13]
          ↑   ↑    ↑
         low mid  high

mid=11 == 11 → ✔ FOUND
```

---

### 3 · Selection Sort `O(n²)`

```
Pass 1: [64, 25, 12, 22, 11]  → find min(11) → swap with pos 0
         [11, 25, 12, 22, 64]

Pass 2: [11, 25, 12, 22, 64]  → find min(12) → swap with pos 1
         [11, 12, 25, 22, 64]

Pass 3: [11, 12, 25, 22, 64]  → find min(22) → swap with pos 2
         [11, 12, 22, 25, 64]

Pass 4: [11, 12, 22, 25, 64]  → already in place ✔
```

---

### 4 · Bubble Sort `O(n²)` with Early Exit

```
Initial:  [5, 3, 8, 4, 2]

Pass 1:   [3, 5, 4, 2, 8]  ← 8 bubbles to end
Pass 2:   [3, 4, 2, 5, 8]  ← 5 bubbles
Pass 3:   [3, 2, 4, 5, 8]
Pass 4:   [2, 3, 4, 5, 8]  ← no swaps → EXIT EARLY ✔
```

---

### 5 · Quick Sort `O(n log n)` avg

```
Array: [10, 80, 30, 90, 40, 50, 70]
Pivot: 70 (last element)

Partition:  [10, 30, 40, 50] | 70 | [80, 90]
                   ↓                      ↓
            recurse left           recurse right

Final: [10, 30, 40, 50, 70, 80, 90]
```

---

## 📊 Complexity Summary

| Algorithm          | Best       | Average    | Worst      | Space  |
|--------------------|------------|------------|------------|--------|
| Array Comparisons  | O(n × m)   | O(n × m)   | O(n × m)   | O(1)   |
| Binary Search      | O(1)       | O(log n)   | O(log n)   | O(1)   |
| Selection Sort     | O(n²)      | O(n²)      | O(n²)      | O(1)   |
| Bubble Sort        | **O(n)**✨ | O(n²)      | O(n²)      | O(1)   |
| Quick Sort         | O(n log n) | O(n log n) | O(n²)      | O(log n)|

> ✨ Bubble Sort achieves O(n) best-case due to the **early-exit optimisation** added in this implementation.

---

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Any terminal / IDE

### Compile & Run

```bash
# Clone the repo
git clone https://github.com/your-username/sorting-algorithms-java.git
cd sorting-algorithms-java

# Compile
javac Main.java

# Run
java Main
```

---

## 💻 Usage Example

```
Size of Array A: 5
Size of Array B: 3
Enter elements of A:
4 2 7 1 9
Enter elements of B:
3 8 1

── Array Comparison ─────────────────────
Comparison Results: 2 4 1

── Sorting Array A (Quick Sort) ─────────
Sorted A: [1, 2, 4, 7, 9]

Enter value to search in A: 7
✔ Found 7 at index 3

── Sorting Array A (Selection Sort) ─────
Sorted: [1, 2, 4, 7, 9]

── Sorting Array A (Bubble Sort) ────────
Sorted: [1, 2, 4, 7, 9]
```

---

## 🗂 Code Structure

```
Main.java
│
├── arrayComparisons(int[] a, int[] b)   — O(n × m)
├── binarySearch(int[] arr, int key)     — O(log n)
├── selectionSort(int[] arr)             — O(n²)
├── bubbleSort(int[] arr)                — O(n²) / O(n) best
├── quickSort(int[] arr, int lo, int hi) — O(n log n)
├── partition(int[] arr, int lo, int hi) — helper for quickSort
├── swap(int[] arr, int i, int j)        — shared utility
└── main(String[] args)                  — entry point / CLI
```

---

## 🔧 Key Improvements Over Original

| # | Improvement | Why It Matters |
|---|-------------|----------------|
| 1 | Overflow-safe `mid = low + (high - low) / 2` | Prevents silent bugs on large arrays |
| 2 | Early-exit flag in Bubble Sort | Reduces O(n²) to O(n) on sorted input |
| 3 | Shared `swap()` helper | DRY principle — one place to fix or audit |
| 4 | Enhanced-for loops where applicable | Cleaner, more idiomatic Java |
| 5 | Demo copies of array for each sort | Allows all three sorts to run from same data |
| 6 | Found index printed in Binary Search | Actionable output, not just "found/not found" |

---

<div align="center">

Made with ☕ Java &nbsp;|&nbsp; Built for learning, not just running

</div>
