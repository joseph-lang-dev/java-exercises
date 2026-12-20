package com.amigoscode._4_datastructures._3_stacks;

// Exercise: Stack Operations
// Learn how to use the Stack data structure - Last In, First Out (LIFO).

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class StackExercises {

    public static void main(String[] args) {

        // TODO: 1 - Create a Stack of Strings called 'stack'
        Stack<String> stack = new Stack<>();


        // TODO: 2 - Push 5 elements onto the stack: "Java", "Python", "C++", "JavaScript", "Go"
        stack.push("Java");
        stack.push("Python");
        stack.push("C++");
        stack.push("JavaScript");
        stack.push("Go");


        // TODO: 3 - Peek at the top element without removing it
        //           Print the result (should be "Go")
        System.out.println(stack.peek());


        // TODO: 4 - Pop an element from the stack and print it
        //           Then print the stack to see the remaining elements
        String topElem = stack.pop();
        System.out.println(topElem);

        for (String word: stack) {
            System.out.println(word);
        }


        // TODO: 5 - Check if the stack is empty using isEmpty()
        //           Print the result
        System.out.println(stack.isEmpty());


        // --- String Reversal ---
        System.out.println("\n--- String Reversal ---");
        String original = "Hello World";
        // TODO: 6 - Use a Stack to reverse the string 'original'
        //           Push each character onto a stack, then pop them all to build the reversed string
        //           Print both original and reversed strings
        Stack<Character> charStack = new Stack<>();
        String res = "";

        for (int i = 0; i < original.length(); i++) {
            char c = original.charAt(i);
            charStack.push(c);
        }

        for (int i = charStack.size() - 1; i >= 0; i-- ) {
            res += charStack.pop();
        }

        System.out.println(original);
        System.out.println(res);



        // --- Balanced Brackets ---
        System.out.println("\n--- Balanced Brackets ---");
        String balanced = "({[()]})";
        String unbalanced = "({[})";
        // TODO: 7 - Implement a balanced brackets checker
        //           Use a Stack to check if a string of brackets is balanced
        //           For each char: if opening bracket, push it; if closing bracket, check
        //           that the top of stack is the matching opening bracket
        //           Test with both 'balanced' and 'unbalanced' strings
        //           Print whether each string is balanced or not
        Stack<Character> bracketStack = new Stack<>();
        Map<Character, Character> map = new HashMap<>();
        map.put('}', '{');
        map.put(')', '(');
        map.put(']', '[');

        boolean isBalanced = true;

        for (int i = 0; i < balanced.length(); i++) {
            char c = balanced.charAt(i);

            if (map.containsValue(c)) {
                bracketStack.push(c);
            } else if (map.containsKey(c)) {
                if (bracketStack.isEmpty() || bracketStack.pop() != map.get(c)) {
                    isBalanced = false;
                    break;
                }
            }
        }

        if (isBalanced && bracketStack.isEmpty()) {
            System.out.println("balanced");
        } else {
            System.out.println("unbalanced");
        }
    }
}
