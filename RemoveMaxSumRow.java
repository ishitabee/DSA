//The Java code reads a matrix, finds the row with the maximum sum, and then prints the matrix after removing that row.
//Code given in Semester 3, DSA lab.

import java.util.*;

public class RemoveMaxSumRow {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input the number of rows and columns
        System.out.print("Enter the number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter the number of columns: ");
        int columns = sc.nextInt();

        // Create the matrix
        int[][] matrix = new int[rows][columns];

        // Input the matrix elements
        System.out.println("Enter the matrix elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print("Element [" + i + "][" + j + "] : ");
                matrix[i][j] = sc.nextInt();
            }
        }

        // Variables to store the maximum row sum and its index
        int maxSum = 0;
        int index = 0;

        // Find the row having the maximum sum
        for (int i = 0; i < rows; i++) {

            int currentRowSum = 0;

            for (int j = 0; j < columns; j++) {
                currentRowSum += matrix[i][j];
            }

            if (i == 0 || currentRowSum > maxSum) {
                maxSum = currentRowSum;
                index = i;
            }
        }

        // Print the matrix after removing the row with the maximum sum
        System.out.println("\nMatrix after removing the row with the maximum sum:");

        for (int i = 0; i < rows; i++) {

            // Skip the row with the maximum sum
            if (i == index)
                continue;

            for (int j = 0; j < columns; j++) {

                if (j > 0)
                    System.out.print(" ");

                System.out.print(matrix[i][j]);
            }

            System.out.println();
        }

        sc.close();
    }
}