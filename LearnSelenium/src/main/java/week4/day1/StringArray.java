package week4.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StringArray {

	public static void main(String[] args) {
		// Step 1: Declare a String array
        String[] companies = {"HCL", "Wipro", "Aspire Systems", "CTS"};

        // Step 2: Add array elements to a list
        List<String> list = new ArrayList<String>();
        for (int i = 0; i < companies.length; i++) {
            list.add(companies[i]);
        }

        // Step 3: Sort the list in ascending order
        Collections.sort(list);
        System.out.println("Sorted list: " + list);

        // Step 4: Iterate in reverse order and print
        System.out.println("Required output:");
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.println(list.get(i));
        }

	}

}
