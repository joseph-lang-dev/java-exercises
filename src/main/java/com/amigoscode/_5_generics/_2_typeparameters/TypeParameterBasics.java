package com.amigoscode._5_generics._2_typeparameters;

/**
 * Exercise: Type Parameter Basics
 *
 * This exercise introduces generic type parameters.
 * You will create a simple generic Container class that can hold
 * any type of object while maintaining type safety.
 *
 * Complete the TODOs below to build and test your generic Container.
 */
public class TypeParameterBasics {

    // TODO: 1 - Declare a generic class Container<T> with a single private field
    //  of type T called "value".
    static class Container<T> {
        private T value;

        Container(T value) {
            this.value = value;
        }

        T getValue () {
            return value;
        }

        void setValue (T value) {
            this.value = value;
        }

        @Override
        public String toString () {
            return "Container{value=" + value + "}";
        }
    }


    // TODO: 2 - Add a constructor to Container that takes a parameter of type T
    //  and assigns it to the "value" field.



    // TODO: 3 - Add a getter method "T getValue()" and a setter method
    //  "void setValue(T value)" to the Container class.


    // TODO: 4 - Add a toString() method to Container that returns
    //  "Container{value=" + value + "}".


    public static void main(String[] args) {

        // TODO: 5 - Create two Container instances:
        //  (a) Container<String> holding the value "Java Generics"
        //  (b) Container<Integer> holding the value 2024
        //  Print both containers using toString().
         Container<String> str = new Container<String>("Java Generics");
         Container<Integer> num = new Container<Integer>(2024);
        System.out.println(str.toString());
        System.out.println(num.toString());


        // TODO: 6 - Demonstrate type safety: try to call setValue(123) on the
        //  Container<String> instance. Comment it out and explain why the
        //  compiler rejects it. Then call setValue with a valid String and
        //  print the updated container.
//        str.setValue(123);
        // This does not compile with a number because the compiler detects the argument passed does not match the parameter declared type
        str.setValue("Hello");
        System.out.println(str.toString());

    }
}
