//Quick Sort using Java.
//As the name suggests, this is the fastest way of sorting.
/*The Quicksort algorithm takes an array of values, chooses one of the values as the 'pivot' element,
 and moves the other values so that lower values are on the left of the pivot element, and higher values
 are on the right of it.*/
//Time complexity for this O(n^2).

import java.util.Scanner;

public class QuickSort {

    static int pivotPartition(int myArray[], int low, int high) {

        // high = last index of array = array size - 1
        int pivotElement = myArray[high];

        int i = low - 1;

        // Moving smaller elements to the left of Pivot element.
        for (int j = low; j < high; j++) {

            if (myArray[j] < pivotElement) {
                i++;

                // Swap myArray[i] and myArray[j]
                int temp = myArray[i];
                myArray[i] = myArray[j];
                myArray[j] = temp;
            }
        }

        // Place pivot in the correct position
        int temp = myArray[i + 1];
        myArray[i + 1] = myArray[high];
        myArray[high] = temp;

        return i + 1;
    }

    // Quick Sort function
    static void quickSort(int myArray[], int low, int high) {

        if (low < high) {

            int pivotIndex = pivotPartition(myArray, low, high);

            quickSort(myArray, low, pivotIndex - 1);      //left side
            quickSort(myArray, pivotIndex + 1, high);     //right side       
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter the size of the array: ");
        int arraySize = sc.nextInt();

        
        int myArray[] = new int[arraySize];

        
        System.out.println("Enter the array elements:");
        for (int element = 0; element < arraySize; element++) {
            myArray[element] = sc.nextInt();
        }

        // Calling Quick Sort recursive function.

        quickSort(myArray, 0, myArray.length - 1);

        
        System.out.println("Sorted Array:");
        for (int element = 0; element < myArray.length; element++) {
            System.out.print(myArray[element] + " ");
        }

        sc.close();
    }
}