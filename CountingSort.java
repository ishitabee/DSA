// Counting Sort using Java.
/* The Counting Sort algorithm sorts an array by counting
   the number of times each value occurs. */
/*The time complexity of counting sort is O(n + k) where n represents the number of elements 
    in the input array and k represents the range of the input data.*/

import java.util.Scanner;

public class CountingSort {

    public static void countingSort(int[] myArray) {

        // Finding the maximum element
        int max_val = myArray[0];
        for (int i = 1; i < myArray.length; i++) {
            if (myArray[i] > max_val) {
                max_val = myArray[i];
            }
        }

        // Creating "count of each element" array
        int[] count = new int[max_val + 1];

        // Storing frequency of each element
        for (int i = 0; i < myArray.length; i++) {
            count[myArray[i]]++;
        }

        // Putting the elements back into the original array
        int index = 0;
        for (int i = 0; i <= max_val; i++) {
            while (count[i] > 0) {
                myArray[index] = i;
                index++;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // User input array size
        System.out.print("Enter the size of the array: ");
        int arraySize = sc.nextInt();

        // Creating array using user-given array size
        int[] myArray = new int[arraySize];

        // Input array elements
        System.out.println("Enter the array elements:");
        for (int i = 0; i < arraySize; i++) {
            myArray[i] = sc.nextInt();
        }

        // Display original array
        System.out.print("Original array: ");
        for (int i = 0; i < myArray.length; i++) {
            System.out.print(myArray[i] + " ");
        }
        System.out.println();

        // Using Counting Sort function
        countingSort(myArray);

        // Display sorted array
        System.out.print("Sorted array: ");
        for (int i = 0; i < myArray.length; i++) {
            System.out.print(myArray[i] + " ");
        }

        sc.close();
    }
}   