package com.amigoscode._5_generics._6_wildcards;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exercise: Unbounded Wildcards (?)
 *
 * The unbounded wildcard <?> represents an unknown type.
 * A List<?> can refer to a list of any type, but you cannot add elements
 * to it (except null) because the compiler does not know the actual type.
 *
 * Complete the TODOs below.
 */
public class UnboundedWildcard {

    // TODO: 1 - Create a static method: void printList(List<?> list)
    //  It should iterate through the list and print each element.
    //  Note: elements come out as Object since the type is unknown.
    static void printList(List<?> list) {
        for (Object item: list) {
            System.out.println(item);
        }
    }


    // TODO: 2 - Create a static method: int getSize(List<?> list)
    //  It should return the size of any list, regardless of its type.
    static int getSize(List<?> list) {
        return list.size();
    }


    public static void main(String[] args) {

        // TODO: 3 - Create three lists:
        //  (a) List<String> with values "Hello", "World"
        //  (b) List<Integer> with values 1, 2, 3
        //  (c) List<Double> with values 1.1, 2.2, 3.3
        //  Call printList() and getSize() with each of them.
        List<String> strList = List.of("Hello", "World");
        List<Integer> intList = List.of(1,2,3);
        List <Double> doubleList = List.of(1.1, 2.2, 3.3);

        printList(strList);
        System.out.println(getSize(strList));

        printList(intList);
        System.out.println(getSize(intList));

        printList(doubleList);
        System.out.println(getSize(doubleList));


        // TODO: 4 - Demonstrate that you CANNOT add elements to a List<?>.
        //  Uncomment the code below, observe the compile error, then comment
        //  it back out. Add a comment explaining why adding is not allowed.
        //
         List<?> unknownList = Arrays.asList("a", "b", "c");
         // unknownList.add("d");       // Why does this not compile?
       //  unknownList.add(1);         // Why does this not compile either?
        //The compiler rejects add("d") even though the list holds Strings, because the compiler only knows declared type and not object type

        // TODO: 5 - Demonstrate what you CAN do with List<?>:
        //  (a) Get the size
        //  (b) Check if it is empty
        //  (c) Read elements as Object
        //  (d) Remove elements (by index or using clear())
        //  Write code showing at least two of these operations on a List<?>.
        List<?> mysteryList = new ArrayList<>(List.of(1,23,3));
        System.out.println(mysteryList.size());
        System.out.println(mysteryList.isEmpty());
        mysteryList.clear();
        System.out.println(mysteryList);



    }
}
