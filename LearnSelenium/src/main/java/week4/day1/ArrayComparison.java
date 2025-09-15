package week4.day1;

import java.util.ArrayList;
import java.util.List;

public class ArrayComparison {

	public static void main(String[] args) {
		 // Declare the arrays
        int[] arr1 = {3, 2, 11, 4, 6, 7};
        int[] arr2 = {1, 2, 8, 4, 9, 7};

        // Add array elements to lists
        List<Integer> list1 = new ArrayList<Integer>();
        List<Integer> list2 = new ArrayList<Integer>();

        for (int i = 0; i < arr1.length; i++) {
            list1.add(arr1[i]);
        }

        for (int i = 0; i < arr2.length; i++) {
            list2.add(arr2[i]);
        }

        // Compare both lists
        System.out.println("Common elements:");

        for (int i = 0; i < list1.size(); i++) {  // iterate through length of list1
            for (int j = 0; j < list2.size(); j++) {  // iterate through length of list2
                if (list1.get(i).equals(list2.get(j))) {
                    System.out.println(list1.get(i));
                }
            }
        }
    }


	}


