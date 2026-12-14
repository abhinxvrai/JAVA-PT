package com.nav.datastructures;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Demonstrates FIFO operations ({@code offer}, {@code peek}, {@code poll}) using {@link Queue}.
 */
public class QueueDemo {

    /**
     * Runs a sample FIFO queue workflow.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.offer("Asha");
        queue.offer("Bala");
        queue.offer("Chitra");

        System.out.println("Queue: " + queue);
        System.out.println("Peek (front): " + queue.peek());
        System.out.println("Poll: " + queue.poll());
        System.out.println("Queue after poll: " + queue);
    }
}
