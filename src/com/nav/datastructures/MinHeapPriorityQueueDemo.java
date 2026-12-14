package com.nav.datastructures;

import java.util.PriorityQueue;

/**
 * Demonstrates Java's default min-heap behavior using {@link PriorityQueue}.
 * <p>
 * Time Complexity: O(log n) insertion/removal, O(1) peek | Space Complexity: O(n)
 */
public class MinHeapPriorityQueueDemo {

    /**
     * Inserts elements into a min-heap and inspects the smallest element.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(30);
        minHeap.add(20);
        minHeap.add(50);
        minHeap.add(70);
        minHeap.add(90);
        minHeap.add(20);

        System.out.println("Min element (peek): " + minHeap.peek());
        System.out.println("Polled min element: " + minHeap.poll());
        System.out.println("Next min element: " + minHeap.peek());
    }
}
