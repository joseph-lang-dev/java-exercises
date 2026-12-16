package com.amigoscode._5_generics._7_typeerasure;

import java.util.ArrayList;
import java.util.List;

/**
 * Exercise: Type Erasure
 *
 * Java generics use "type erasure" -- the compiler enforces type safety at
 * compile time, then removes (erases) all generic type information at runtime.
 * This means List<String> and List<Integer> are both just List at runtime.
 *
 * This exercise explores the consequences and limitations of type erasure.
 *
 * Complete the TODOs below.
 */
public class TypeErasureDemo {

    public static void main(String[] args) {

        // TODO: 1 - Create a List<String> and a List<Integer>.
        //  Add some elements to each. Then compare their getClass() values
        //  using == and print the result.
        //  Example: System.out.println(stringList.getClass() == intList.getClass());
        //  Are they the same class at runtime? Add a comment explaining why.
        List<String> strList = new ArrayList<>(List.of("hello", "bob"));
        List<Integer> intList = new ArrayList<>(List.of(1,2,3));
        System.out.println(strList.getClass() == intList.getClass());
        // The classes are the same because generics only works at compile time and at runtime they are both just ArrayList




        // TODO: 2 - Demonstrate that generic type info is lost at runtime.
        //  Print the getClass().getName() of both lists from TODO 1.
        //  Add a comment explaining what you see -- do the class names
        //  include <String> or <Integer>? Why not?
        System.out.println(strList.getClass().getName());
        System.out.println(intList.getClass().getName());
        // They don't include the generic object types because they are only used at compile time, not runtime


        // TODO: 3 - Show that instanceof works with raw types but NOT with
        //  parameterized types. Uncomment the code below, observe the error,
        //  then comment it back out. Write the correct version using the raw type.
        //
         // if (strList instanceof ArrayList<String>) { }  // Does this compile?
        //
        //  Write the working version:
        // if (strList instanceof ArrayList) { ... }
        //  Add a comment explaining why you cannot use instanceof with generics.
        // instanceof is a runtime check and at runtime the generic type has already been erased


        // TODO: 4 - Show that you cannot create a generic array.
        //  Uncomment the line below and observe the compile error.
        //  Comment it back out and add an explanation.
        //
        // public static <T> T[] createArray(int size) {
         //   return new T[size];  // Why doesn't this compile?
        // }
        //
        //  Explain: Since T is erased at runtime, the JVM would not know
        //  what type of array to create. What workaround exists?
        // We are using an array here and its type is checked at runtime where as if we were using
        // an list that gets checked at compile time so generics work fine
        // The workaround would be to use an ArrayList since that is checked at compile time and not runtime
        // like an array


        // TODO: 5 - Add a comment below summarizing:
        //  (a) What is type erasure?
        //  (b) When does it happen (compile-time or runtime)?
        //  (c) What are the main limitations it causes?
        //      (List at least 3: instanceof, array creation, and one more)
        //  (d) Why did Java choose type erasure? (Hint: backward compatibility)
        // a) type erasure the the removal of generic types at compile time
        // b) compile time
        // c) the main limitation include: you can't check the declared type using instanceof, or use generics with arrays
        // since they check types at runtime, and objects declared as different types have the same class type when compared
        // d) Java chose type erasure to ensure backward compatability so at runtime the new generic type list will
        // still be ran as a regular List object type

    }
}
