# Java Data Structures, Algorithms & Core OOP (`JAVA-PT`)

A structured collection of Java Data Structures, Algorithms, Recursion, Core Language Fundamentals, and Object-Oriented Programming (MVC) implementations—written with clean package organization, Javadoc documentation, and time/space complexity analysis.

## Highlights & Skills Demonstrated

- **Data Structures:** Arrays, Singly Linked List, HashMap, HashSet, Queue (`LinkedList`), Min-Heap (`PriorityQueue`), `ArrayList`
- **Algorithmic Patterns:** Two Pointers, Sliding Window (fixed & variable), Binary Search (standard & rotated sorted array), Prefix/Suffix Sums, Interval Merging, Matrix Manipulation, Divide-and-Conquer
- **Sorting & Searching:** Merge Sort, Insertion Sort, Selection Sort, Binary Search, Linear Search
- **Core Java & OOP:** Encapsulation, MVC layering (`model`, `controller`, `view`), `String`/`StringBuilder`/`StringBuffer` internals, `BigInteger` recursion, resource-safe I/O (`try-with-resources`)

## Project Structure

```text
JAVA-PT/
├── .gitignore
├── LICENSE
├── README.md
└── src/com/nav/
    ├── algorithms/
    │   ├── arrays/         # Sliding window, two pointers, prefix/suffix sums, matrix & interval ops
    │   ├── recursion/      # Factorial (BigInteger), memoized Fibonacci, fast power, string reverse
    │   ├── searching/      # Binary search, linear search, rotated sorted array search
    │   ├── sorting/        # Merge sort, insertion sort, selection sort, descending sort
    │   └── strings/        # Anagram checker, longest unique substring, palindrome, string builders
    ├── datastructures/     # Custom SinglyLinkedList, HashMap, HashSet, Queue, PriorityQueue demos
    ├── fundamentals/       # Primality, Armstrong, leap year, complexity demos, CLI calculator
    └── oop/
        ├── model/          # Employee domain entity
        ├── controller/     # EmployeeController managing records
        └── view/           # EmployeeManagementApp console entry point
```

## Module Index

| Package | Key Implementations | Focus |
| --- | --- | --- |
| `com.nav.algorithms.arrays` | `MergeIntervals`, `RotateMatrix90`, `SpiralMatrixTraversal`, `SlidingWindowMinSubarray`, `BestTimeToBuyAndSellStock`, `TwoSumSorted`, `PeakElementFinder` | O(n) & O(log n) array/matrix patterns |
| `com.nav.algorithms.searching` | `BinarySearch`, `SearchRotatedSortedArray`, `LinearSearch` | O(log n) & O(n) search strategies |
| `com.nav.algorithms.sorting` | `MergeSort`, `InsertionSort`, `SelectionSort`, `DescendingSortDemo` | Comparison-based sorting |
| `com.nav.algorithms.strings` | `LongestSubstringWithoutRepeating`, `AnagramChecker`, `PalindromeChecker`, `StringBasicsDemo` | Sliding window & frequency maps |
| `com.nav.algorithms.recursion` | `RecursiveFactorial`, `RecursiveFibonacci`, `RecursivePower`, `RecursiveSum` | Memoization & binary exponentiation |
| `com.nav.datastructures` | `SinglyLinkedList`, `FrequencyCounterMap`, `HashSetOperationsDemo`, `MinHeapPriorityQueueDemo`, `QueueDemo` | Custom & JCF data structures |
| `com.nav.fundamentals` | `PrimeChecker`, `ArmstrongNumber`, `LeapYearChecker`, `MenuCalculator`, `ComplexityExamples` | Core Java & Big-O basics |
| `com.nav.oop.*` | `Employee`, `EmployeeController`, `EmployeeManagementApp` | Clean MVC separation |

## Getting Started

**Prerequisites:** Java Development Kit (JDK) 17 or newer.

### Compile all sources

```bash
javac -d out $(find src -name "*.java")
```

On Windows PowerShell:

```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force -Path out | Out-Null
javac -d out $files
```

### Run an example

```bash
java -cp out com.nav.algorithms.searching.SearchRotatedSortedArray
java -cp out com.nav.algorithms.arrays.MergeIntervals
java -cp out com.nav.datastructures.SinglyLinkedList
```

## License

This project is licensed under the [MIT License](LICENSE).
