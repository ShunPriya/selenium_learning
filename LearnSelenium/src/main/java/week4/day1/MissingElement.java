package week4.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MissingElement {

	public static void main(String[] args) {
		// Step 1: Declare the array
        int[] numbers = {1, 2, 3, 4, 10, 6, 8};

        // Step 2: Add array elements to a list
        List<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i < numbers.length; i++) {
            list.add(numbers[i]);
        }

        // Step 3: Sort the list in ascending order
        Collections.sort(list);
        System.out.println("Sorted list: " + list);

        // Step 4: Check for missing numbers
        for (int i = 0; i < list.size() - 1; i++) {
            int current = list.get(i);
            int next = list.get(i + 1);

            if (current + 1 != next) {
                // If gap is found, print the missing numbers in between
                for (int missing = current + 1; missing < next; missing++) {
                    System.out.println("Missing number: " + missing);
                }
            }
        }

	}

}
