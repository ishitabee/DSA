//Java program that multiplies two matrices and then prints the transpose of the result.

import java.util.Scanner;

public class MatrixMultiplication {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input for first matrix
        System.out.print("Enter the number of rows for the first matrix: ");
        int rows1 = sc.nextInt();

        System.out.print("Enter the number of columns for the first matrix: ");
        int cols1 = sc.nextInt();

        int[][] firstMatrix = new int[rows1][cols1];

        System.out.println("Enter the elements of the first matrix:");
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols1; j++) {
                firstMatrix[i][j] = sc.nextInt();
            }
        }

        // Input for second matrix
        System.out.print("Enter the number of rows for the second matrix: ");
        int rows2 = sc.nextInt();

        System.out.print("Enter the number of columns for the second matrix: ");
        int cols2 = sc.nextInt();

        int[][] secondMatrix = new int[rows2][cols2];

        System.out.println("Enter the elements of the second matrix:");
        for (int i = 0; i < rows2; i++) {
            for (int j = 0; j < cols2; j++) {
                secondMatrix[i][j] = sc.nextInt();
            }
        }

        // Check if multiplication is possible
        if (cols1 != rows2) {
            System.out.println("Matrix multiplication not possible");
            return;
        }

        // Multiply the matrices
        int[][] resultMatrix = new int[rows1][cols2];

        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols2; j++) {
                for (int k = 0; k < cols1; k++) {
                    resultMatrix[i][j] += firstMatrix[i][k] * secondMatrix[k][j];
                }
            }
        }

        // Display multiplied matrix
        System.out.println("\nMatrix multiplication:");
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols2; j++) {
                System.out.print(resultMatrix[i][j] + " ");
            }
            System.out.println();
        }

        // Display transpose
        System.out.println("\nTranspose of the multiplied matrix:");
        for (int i = 0; i < cols2; i++) {
            for (int j = 0; j < rows1; j++) {
                System.out.print(resultMatrix[j][i] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}