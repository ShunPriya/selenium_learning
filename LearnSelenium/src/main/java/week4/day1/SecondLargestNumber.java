package week4.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SecondLargestNumber {

	public static void main(String[] args) {
		  // Step 1: Declare the array
        int[] numbers = {3, 2, 11, 4, 6, 7};

        // Step 2: Add array elements to a list
        List<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i < numbers.length; i++) {
            list.add(numbers[i]);
        }

        // Step 3: Sort the list in ascending order
        Collections.sort(list);
        System.out.println("Sorted list: " + list);

        // Step 4: Find the index of the second largest number
        int index = list.size() - 2;

        // Step 5: Get the value at that index
        int secondLargest = list.get(index);

        // Step 6: Print the second largest number
        System.out.println("Second largest number: " + secondLargest);
    }


	}


