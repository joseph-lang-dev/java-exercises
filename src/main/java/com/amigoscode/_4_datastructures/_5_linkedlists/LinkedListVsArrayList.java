package com.amigoscode._4_datastructures._5_linkedlists;

// Exercise: LinkedList vs ArrayList Performance Comparison
// Understand when to use LinkedList vs ArrayList by measuring operation times.

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListVsArrayList {

    public static void main(String[] args) {

        // TODO: 1 - Create both an ArrayList<Integer> and a LinkedList<Integer>
        //           Fill each with 10000 elements (0 to 9999) using a for loop

        ArrayList<Integer> array = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();

        for (int i = 0; i < 10_000; i++) {
            array.add(i);
            linkedList.add(i);
        }

        // TODO: 2 - Measure time to add an element at the beginning (index 0) for both lists
        long startTimeArray = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            array.add(0, i);
        }
        long endTimeArray = System.nanoTime();

        long startTimeList = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            linkedList.add(0, i);
        }
        long endTimeList = System.nanoTime();

        System.out.println("ArrayList add at beginning: " + (endTimeArray - startTimeArray) / 1_000_000.0 + " ms");
        System.out.println("LinkedList add at beginning: " + (endTimeList - startTimeList) / 1_000_000.0 + " ms");

        // TODO: 3 - Measure time to add an element at the end for both lists
        startTimeArray = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            array.add(i);
        }
        endTimeArray = System.nanoTime();

        startTimeList = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            linkedList.add(i);
        }
        endTimeList = System.nanoTime();

        System.out.println("ArrayList add at end: " + (endTimeArray - startTimeArray) / 1_000_000.0 + " ms");
        System.out.println("LinkedList add at end: " + (endTimeList - startTimeList) / 1_000_000.0 + " ms");

        // TODO: 4 - Measure time to get an element at the middle index for both lists
        startTimeArray = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            array.get(array.size() / 2);
        }
        endTimeArray = System.nanoTime();

        startTimeList = System.nanoTime();
        for (int i = 0; i < 1_000; i++) {
            linkedList.get(linkedList.size() / 2);
        }
        endTimeList = System.nanoTime();

        System.out.println("ArrayList get middle: " + (endTimeArray - startTimeArray) / 1_000_000.0 + " ms");
        System.out.println("LinkedList get middle: " + (endTimeList - startTimeList) / 1_000_000.0 + " ms");

        // TODO: 5 - Print a summary explaining the differences
        System.out.println("\n--- Summary ---");
        System.out.println("- LinkedList is faster for insertions at the beginning O(1) because it only updates node pointers, while ArrayList O(n) has to shift every existing element right.");
        System.out.println("- ArrayList is faster for random access O(1) because it calculates the exact memory address directly from the index, while LinkedList(O(n) must traverse nodes from the start or end.");
        System.out.println("- Choose ArrayList when you do frequent reads/lookups or append to the end. Choose LinkedList when you frequently insert or remove at the beginning (like a queue/deque).");



        // TODO: 2 - Measure time to add an element at the beginning (index 0) for both lists
        //           Use System.nanoTime() before and after the operation
        //           Perform the add(0, value) operation 1000 times for each list
        //           Print the time taken for each in milliseconds
        //           (divide nanoseconds by 1_000_000 to get milliseconds)


        // TODO: 3 - Measure time to add an element at the end for both lists
        //           Perform the add(value) operation 1000 times for each list
        //           Print the time taken for each


        // TODO: 4 - Measure time to get an element at the middle index for both lists
        //           Perform get(list.size() / 2) operation 1000 times for each list
        //           Print the time taken for each


        // TODO: 5 - Print a summary explaining the differences
        //           Use System.out.println() to explain:
        //           - Why LinkedList is faster for insertions at the beginning
        //           - Why ArrayList is faster for random access (get by index)
        //           - When you would choose one over the other

    }
}
