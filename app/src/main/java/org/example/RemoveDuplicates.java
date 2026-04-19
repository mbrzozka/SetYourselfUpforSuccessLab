package org.example;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {
    public static <T> ArrayList<T> removeDuplicates(ArrayList<T> list) {
        // Use a HashSet to track seen items and an ArrayList to store results
        Set<T> seen = new HashSet<>();
        ArrayList<T> result = new ArrayList<>();
        // For each item in the input list, add it to the result if it hasn't been seen before
        for (T item : list) {
            if (!seen.contains(item)) {
                seen.add(item);
                result.add(item);
            }
        }
        // Return the list of unique items
        return result;
    }
}