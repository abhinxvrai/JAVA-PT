package com.nav.datastructures;

import java.util.ArrayList;
import java.util.List;

/**
 * Demonstrates type-safe {@link List} and {@link ArrayList} usage with Java generics.
 */
public class ArrayListDemo {

    /**
     * Populates and displays integer and string {@link ArrayList} collections.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(100);
        numbers.add(200);
        numbers.add(300);
        numbers.add(400);
        System.out.println("Numbers: " + numbers);

        List<String> names = new ArrayList<>();
        names.add("Rahul");
        names.add("Pushkar");
        names.add("Asha");
        System.out.println("Names: " + names);
    }
}
