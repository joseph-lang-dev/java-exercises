package com.amigoscode._4_datastructures._7_maps;

// Exercise: Word Frequency Counter using HashMap
// A practical exercise to count word occurrences in a sentence.

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HashMapWordCount {

    public static void main(String[] args) {

        String sentence = "the cat sat on the mat and the cat ate the rat on the mat";

        // TODO: 1 - Split the sentence into an array of words using split(" ")
        String[] arr = sentence.split(" ");


        // TODO: 2 - Create a HashMap<String, Integer> called 'wordCount'
        //           Iterate through the words array and count the frequency of each word
        //           Hint: use getOrDefault(word, 0) + 1 to increment the count
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word: arr) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }


        // TODO: 3 - Print each word and its count by iterating over the map
        //           Format: "<word>: <count>"
        for (Map.Entry<String, Integer> entry: wordCount.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }


        // TODO: 4 - Find and print the most frequent word
        //           Iterate through the entrySet and track the entry with the highest value
        int highestVal = 0;
        String mostFreqWord = "";

        for (Map.Entry<String, Integer> entry: wordCount.entrySet()) {
            if (entry.getValue() > highestVal) {
                highestVal = entry.getValue();
                mostFreqWord = entry.getKey();
            }
        }
        System.out.println("Most frequent word " + mostFreqWord + ", count: " + highestVal);


        // TODO: 5 - Find and print all words that appear only once
        //           Iterate through the entrySet and collect entries where value == 1
        List<String> list = new ArrayList<>();

        for (Map.Entry<String, Integer> entry: wordCount.entrySet()) {
            if (entry.getValue() == 1) {
                list.add(entry.getKey());
            }
        }

        System.out.println(list);


        // TODO: 6 - Sort the map entries by value (frequency) in descending order and print
        //           Hint: create a List from entrySet(), then sort using a Comparator
        //           that compares entry values in reverse order
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(wordCount.entrySet());
        entries.sort((a,b) -> b.getValue() - a.getValue());
        System.out.println(entries);
    }
}
