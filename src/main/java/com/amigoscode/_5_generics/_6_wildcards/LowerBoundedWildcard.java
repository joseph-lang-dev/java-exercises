package com.amigoscode._5_generics._6_wildcards;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exercise: Lower Bounded Wildcards (? super T)
 *
 * A lower bounded wildcard <? super Integer> accepts Integer and all its
 * supertypes (Number, Object). This is useful when you want to WRITE to
 * a generic structure.
 *
 * PECS principle: Producer Extends, Consumer Super.
 * When a list CONSUMES values (you write to it), use "super".
 *
 * Complete the TODOs below.
 */
public class LowerBoundedWildcard {

    // TODO: 1 - Create a static method: void addNumbers(List<? super Integer> list)
    //  It should add the integers 1, 2, and 3 to the list.
    //  This works because any list that holds Integer or a supertype of Integer
    //  can safely accept Integer values.
    static void addNumbers(List<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);
    }


    // TODO: 2 - Create a static method:
    //  <T> void moveElements(List<? extends T> source, List<? super T> destination)
    //  It should read each element from source and add it to destination.
    //  This is the PECS principle in action:
    //    source uses "extends" because it PRODUCES elements (we read from it)
    //    destination uses "super" because it CONSUMES elements (we write to it)
    static <T> void moveElements(List<? extends T> source, List<? super T> destination) {
        for (T element: source) {
            destination.add(element);
        }
    }


    public static void main(String[] args) {

        // TODO: 3 - Call addNumbers() with three different list types:
        //  (a) List<Integer>   - Integer is Integer (exact match)
        //  (b) List<Number>    - Number is a supertype of Integer
        //  (c) List<Object>    - Object is a supertype of Integer
        //  Print each list after calling addNumbers().
        List<Integer> intList = new ArrayList<>(List.of(1,2,3,4,5));
        addNumbers(intList);
        System.out.println(intList);

        List<Number> numList = new ArrayList<>(List.of(1,3,5,9,10));
        addNumbers(numList);
        System.out.println(numList);

        List<Object> objList = new ArrayList<>(List.of(new Object(), new Object(), new Object()));
        addNumbers(objList);
        System.out.println(objList);



        // TODO: 4 - Demonstrate that you CAN add Integer to List<? super Integer>.
        //  Create a List<? super Integer> variable, assign a new ArrayList<Number>()
        //  to it, and add several Integer values. Print the list.
        //  Then try adding a Double and observe/explain the compile error (commented out).
        //
        List<? super Integer> intList2 = new ArrayList<Number>();
        intList2.add(1);
        intList2.add(2);
        intList2.add(3);
        intList2.add(4);
        intList2.add(5);
        System.out.println(intList2);
        // intList2.add(3.14);  // Why doesn't this compile even though list holds Numbers?
        // It does not compile because the compiler only checks the variable type, not the object type.
        // List<? super Integer> could be pointing to a List<Integer>, which can't hold a Double,
        // so the compiler only allows adding Integers.



        // TODO: 5 - Use moveElements() to move elements from a List<Integer> source
        //  to a List<Number> destination. Print the destination list to verify.
        List<Integer> intList3 = new ArrayList<>(List.of(1,5,10,15,20));
        List<Number> destination = new ArrayList<>();
        moveElements(intList3, destination);
        System.out.println(destination);


        // TODO: 6 - Add a comment below explaining the PECS principle
        //  (Producer Extends, Consumer Super) as it applies to this exercise.
        //  Why is "super" appropriate when the list is a CONSUMER (we write to it)?
        //  How does this complement the "extends" wildcard?
        /*
            "super" is appropriate when the list is a CONSUMER because it allows the Type and its superclasses which can all hold the Type so it is safe to write to for the specified Type

            "extends" complements this because it makes reading the target Type or subclasses all of which can be represented by the Type since it is the upperbound
        */

    }
}
