package com.amigoscode._5_generics._5_boundedtypes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Exercise: Upper Bounded Type Parameters
 *
 * This exercise demonstrates bounded type parameters using "extends".
 * When you write <T extends Number>, T can only be Number or its subclasses
 * (Integer, Double, Long, etc.). This lets you call Number methods like
 * doubleValue() on values of type T.
 *
 * Complete the TODOs below.
 */
public class UpperBound {

    // TODO: 1 - Create a static generic method: <T extends Number> double sum(List<T> list)
    //  It should return the sum of all elements as a double.
    //  Use the doubleValue() method on each element (available because T extends Number).
    static <T extends Number> double sum (List<T> list) {
        double sum = 0;

        for (T num: list) {
            sum = sum + num.doubleValue();
        }
        return sum;
    }


    // TODO: 2 - Create a static generic method: <T extends Number> T findMax(List<T> list)
    //  It should return the largest element in the list.
    //  Compare elements using doubleValue(). If the list is empty, return null.
    static <T extends Number> T findMax(List<T> list) {
        if (list.isEmpty()) return null;
        T largestElement = list.get(0);

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).doubleValue() > largestElement.doubleValue()) {
                largestElement = list.get(i);
            }
        }
        return largestElement;

    }


    // TODO: 3 - Create a generic class NumberBox<T extends Number> with a private T field
    //  called "number" and a constructor that takes T.
    static class NumberBox<T extends Number> {
        private T number;

        NumberBox(T number) {
            this.number = number;
        }

        boolean isPositive() {
            return number.doubleValue() > 0;
        }

        int toInt() {
            return number.intValue();
        }

        double toDouble() {
            return number.doubleValue();
        }

    }



    // TODO: 4 - In NumberBox, add an isPositive() method that returns true if the
    //  stored number's doubleValue() is greater than 0.



    // TODO: 5 - In NumberBox, add toInt() and toDouble() conversion methods that
    //  return the stored number as an int (using intValue()) and as a double
    //  (using doubleValue()) respectively.


    public static void main(String[] args) {

        // TODO: 6 - Test sum() and findMax() with:
        //  (a) A List<Integer> e.g., Arrays.asList(1, 2, 3, 4, 5)
        //  (b) A List<Double> e.g., Arrays.asList(1.5, 2.5, 3.5)
        //  Print the results for each.
        //  Also create a NumberBox<Integer> and NumberBox<Double> and test
        //  isPositive(), toInt(), and toDouble().
        System.out.println(sum(new ArrayList<>(Arrays.asList(1,2,3,4,5))));
        System.out.println(sum(new ArrayList<>(Arrays.asList(1.2,1.5,2.3,4.5))));

        System.out.println(findMax(new ArrayList<>(Arrays.asList(1,2,3,4,5))));
        System.out.println(findMax(new ArrayList<>(Arrays.asList(1.2,1.5,2.3,4.5))));

        NumberBox<Integer> numBox1 = new NumberBox<>(5);
        NumberBox<Double> numBox2 = new NumberBox<>(2.5);

        System.out.println(numBox1.isPositive());
        System.out.println(numBox2.isPositive());
        System.out.println(numBox1.toInt());
        System.out.println(numBox2.toInt());
        System.out.println(numBox1.toDouble());
        System.out.println(numBox2.toDouble());


        // TODO: 7 - Uncomment the line below and observe the compile error.
        //  Then comment it back out and add a comment explaining why it fails.
        //
        // List<String> strings = Arrays.asList("a", "b");
        // double result = sum(strings);  // Why does this not compile?
        // This does not compile because data type string is not a Number or a subclass of Number

    }
}
