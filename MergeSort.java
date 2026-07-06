//Merge Sort using Java.
/*The Merge Sort algorithm is a divide-and-conquer algorithm that sorts an array by 
first breaking it down into smaller arrays,and then building the array back together 
the correct way so that it is sorted.*/
//Time complexity for this is O(n log n).


public class MergeSort {

    // l = left , m = middle , r = right
    
    static void merge(int myArray[], int l, int m, int r){
        
        // Find sizes of two subarrays to be merged
        int leftQty = m - l + 1;
        int rightQty = r - m;

        // Create temporary subarrays
        int leftSubArray[] = new int[leftQty];
        int rightSubArray[] = new int[rightQty];

        // Copying data to temporary subarrays
        for (int i = 0; i < leftQty; i++)
            leftSubArray[i] = myArray[l + i];
        for (int j = 0; j < rightQty; j++)
            rightSubArray[j] = myArray[m + 1 + j];

        // Merge the temporary subarrays

        // Initial indices of left and right subarrays
        int i = 0, j = 0;

        // Initial index of merged subarray array
        int k = l;

        while (i < leftQty && j < rightQty) {
            if (leftSubArray[i] <= rightSubArray[j]) {
                myArray[k] = leftSubArray[i];
                i++;
            }
            else {
                myArray[k] = rightSubArray[j];
                j++;
            }
            k++;
        }

        // Remaining elements of leftSubArray[]
        while (i < leftQty) {
            myArray[k] = leftSubArray[i];
            i++;
            k++;
        }

        // Remaining elements of rightSubArray[] 
        while (j < rightQty) {
            myArray[k] = rightSubArray[j];
            j++;
            k++;
        }
    }

    // The main function to merge all the divided subarrays.
    static void mergeSort(int myArray[], int l, int r){
        
        if (l < r) {

            // Finding the middle point
            int m = l + (r - l) / 2;

           
            mergeSort(myArray, l, m);
            mergeSort(myArray, m + 1, r);

            
            merge(myArray, l, m, r);
        }
    }

    
    public static void main(String args[]){
        
        int myArray[] = {20, 11, 30, 10, 12, 6, 18, 1};
        int arraySize = myArray.length;

        //Printing original array.
        System.out.print("Original Array: ");
        for (int i = 0; i < arraySize; i++) {
            System.out.print(myArray[i] + " ");
        }
        System.out.println();
        
        //Sorting the array using Merge Sort
        mergeSort(myArray, 0, arraySize - 1);
        
        //Printing sorted array.
        System.out.print("Sorted Array: ");
        for (int i = 0; i < arraySize; i++){
            System.out.print( myArray[i] + " ");
        }
        System.out.println();
    }
}
